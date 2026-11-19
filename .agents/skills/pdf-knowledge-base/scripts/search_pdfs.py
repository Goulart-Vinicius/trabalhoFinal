#!/usr/bin/env python3
"""
search_pdfs.py - Ferramenta de busca e consulta aos PDFs de arquitetura e backend (SATC).
Permite vasculhar todos os slides em /pdfs, buscar palavras-chave, listar tópicos e exibir slides.
"""

import os
import sys
import json
import argparse
import subprocess
import re
from pathlib import Path

# Localização base dos PDFs e do cache
PROJECT_ROOT = Path(__file__).resolve().parents[4]  # .agents/skills/pdf-knowledge-base/scripts -> root
POSSIBLE_PDF_DIRS = [
    PROJECT_ROOT / "pdfs",
    Path("/pdfs"),
    Path.cwd() / "pdfs",
]

CACHE_FILE = Path(__file__).resolve().parent.parent / ".cache" / "pdf_index.json"


def find_pdf_dir():
    for d in POSSIBLE_PDF_DIRS:
        if d.exists() and d.is_dir() and any(d.glob("*.pdf")):
            return d
    return None


def extract_text_from_pdf(pdf_path):
    """Extrai texto do PDF página a página usando pdftotext."""
    cmd = ["pdftotext", str(pdf_path), "-"]
    try:
        res = subprocess.run(cmd, stdout=subprocess.PIPE, stderr=subprocess.PIPE, text=True, check=True)
        # pdftotext separa páginas com '\x0c' (form feed)
        pages_raw = res.stdout.split("\x0c")
        pages = []
        for p in pages_raw:
            cleaned = p.strip()
            if cleaned:
                pages.append(cleaned)
        return pages
    except Exception as e:
        sys.stderr.write(f"Erro ao extrair {pdf_path}: {e}\n")
        return []


def build_or_load_index(refresh=False):
    pdf_dir = find_pdf_dir()
    if not pdf_dir:
        sys.stderr.write("Diretório de PDFs não encontrado!\n")
        sys.exit(1)

    CACHE_FILE.parent.mkdir(parents=True, exist_ok=True)

    if not refresh and CACHE_FILE.exists():
        try:
            with open(CACHE_FILE, "r", encoding="utf-8") as fp:
                return json.load(fp), pdf_dir
        except Exception:
            pass

    # Construir índice
    index = {}
    pdf_files = sorted(pdf_dir.glob("*.pdf"))
    for pdf in pdf_files:
        topic_key = pdf.stem
        pages = extract_text_from_pdf(pdf)
        index[topic_key] = {
            "filename": pdf.name,
            "path": str(pdf),
            "total_pages": len(pages),
            "pages": pages,
        }

    with open(CACHE_FILE, "w", encoding="utf-8") as fp:
        json.dump(index, fp, ensure_ascii=False, indent=2)

    return index, pdf_dir


def list_topics(index):
    print("=" * 70)
    print("📚 TÓPICOS DISPONÍVEIS NA BASE DE CONHECIMENTO (/pdfs)")
    print("=" * 70)
    for key, data in sorted(index.items()):
        total = data["total_pages"]
        # Extrai primeiro título significativo do slide 1 ou 2
        title = key
        if data["pages"]:
            first_lines = [l.strip() for l in data["pages"][0].splitlines() if l.strip()]
            if first_lines:
                title = first_lines[0]
        print(f"• {key:38} | {total:2} slides | {title}")
    print("=" * 70)


def search_index(index, query, topic_filter=None, max_results=20):
    query_terms = [q.strip().lower() for q in query.split() if q.strip()]
    if not query_terms:
        print("Informe um termo de busca válido.")
        return

    results = []

    for topic_key, data in index.items():
        if topic_filter:
            tf = topic_filter.lower()
            if tf not in topic_key.lower() and tf not in data["filename"].lower():
                continue

        for page_idx, page_text in enumerate(data["pages"], start=1):
            page_lower = page_text.lower()
            if all(term in page_lower for term in query_terms):
                # Encontra linhas correspondentes
                lines = page_text.splitlines()
                matching_lines = []
                for l_idx, line in enumerate(lines):
                    if any(term in line.lower() for term in query_terms):
                        start = max(0, l_idx - 1)
                        end = min(len(lines), l_idx + 2)
                        snippet = "\n    ".join(lines[start:end])
                        matching_lines.append(snippet)

                results.append({
                    "topic": topic_key,
                    "filename": data["filename"],
                    "page": page_idx,
                    "total_pages": data["total_pages"],
                    "snippets": matching_lines[:2],
                    "full_page": page_text,
                })

    print(f"\n🔍 Busca por '{query}'" + (f" no tópico '{topic_filter}'" if topic_filter else "") + f": {len(results)} resultado(s) encontrado(s).\n")

    for i, res in enumerate(results[:max_results], 1):
        print(f"[{i}] {res['filename']} — Slide {res['page']}/{res['total_pages']}")
        for snip in res["snippets"]:
            print(f"    {snip}")
        print("-" * 60)

    if len(results) > max_results:
        print(f"... e mais {len(results) - max_results} resultados. Refine sua busca.")


def show_slide(index, topic_query, page_num):
    matched_key = None
    for key in index:
        if topic_query.lower() in key.lower():
            matched_key = key
            break

    if not matched_key:
        print(f"Tópico '{topic_query}' não encontrado.")
        return

    topic_data = index[matched_key]
    if page_num < 1 or page_num > topic_data["total_pages"]:
        print(f"Número de slide inválido: {page_num} (Total: {topic_data['total_pages']})")
        return

    slide_text = topic_data["pages"][page_num - 1]
    print("=" * 70)
    print(f"📄 {topic_data['filename']} — Slide {page_num}/{topic_data['total_pages']}")
    print("=" * 70)
    print(slide_text)
    print("=" * 70)


def main():
    parser = argparse.ArgumentParser(description="Busca em PDFs de Arquitetura e Backend (/pdfs)")
    parser.add_argument("-q", "--query", help="Termo de busca (palavra-chave ou frase)")
    parser.add_argument("-t", "--topic", help="Filtro opcional por tópico (ex.: 15, rest, security, jpa)")
    parser.add_argument("-l", "--list", action="store_true", help="Listar todos os tópicos disponíveis")
    parser.add_argument("-s", "--show", nargs=2, metavar=("TOPIC", "PAGE"), help="Exibir slide específico de um tópico (ex.: -s 15 7)")
    parser.add_argument("--refresh", action="store_true", help="Forçar reindexação dos PDFs")

    args = parser.parse_args()

    index, _ = build_or_load_index(refresh=args.refresh)

    if args.list:
        list_topics(index)
    elif args.show:
        topic_name = args.show[0]
        try:
            page = int(args.show[1])
            show_slide(index, topic_name, page)
        except ValueError:
            print("Número de página deve ser inteiro.")
    elif args.query:
        search_index(index, args.query, topic_filter=args.topic)
    else:
        parser.print_help()


if __name__ == "__main__":
    main()

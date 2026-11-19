#!/usr/bin/env python3
"""
extract_all_topics.py - Gera os arquivos de referência markdown a partir dos textos extraídos dos PDFs.
"""

import os
import json
from pathlib import Path

BASE_DIR = Path(__file__).resolve().parent.parent
REFERENCES_DIR = BASE_DIR / "references"
CACHE_FILE = BASE_DIR / ".cache" / "pdf_index.json"

REFERENCES_DIR.mkdir(parents=True, exist_ok=True)

# Vamos garantir que os resumos e diretrizes sejam ricos, estruturados e fiéis aos slides
TOPIC_METADATA = {
    "topico09-spring_web": {
        "title": "Tópico 09 - Spring Web & Estrutura de Projeto",
        "category": "Fundamentos & Camadas",
        "description": "Ecossistema Spring, Spring Boot, Spring Initializr, injeção de dependências e controladores REST.",
        "key_points": [
            "Spring Boot simplifica configurações por convenção e traz servidor embutido (Tomcat).",
            "Estrutura padrão de pacotes: controller, service, repository, model, dto, config, exception.",
            "Anotações de componentes: @RestController, @Service, @Repository, @Component.",
            "Endpoints HTTP: @RequestMapping, @GetMapping, @PostMapping, @PutMapping, @DeleteMapping.",
            "Parâmetros da requisição: @PathVariable (URIs REST), @RequestParam (filtros e paginação), @RequestBody (payloads JSON).",
            "Injeção de dependência preferencial via construtor com campos 'private final' (garante imutabilidade e testabilidade)."
        ]
    },
    "topico10-persistencia_de_dados": {
        "title": "Tópico 10 - Persistência de Dados & Spring Data JPA",
        "category": "Persistência",
        "description": "Mapeamento objeto-relacional (ORM), ciclo de vida de entidades JPA e repositórios Spring Data.",
        "key_points": [
            "Diferença entre dados persistentes (banco de dados) e dados efêmeros (memória/sessão).",
            "Entidades JPA anotadas com @Entity, @Table, chave primária com @Id e @GeneratedValue.",
            "Uso de JpaRepository<Entidade, TipoId> para operações padrão de CRUD e paginação sem código boilerplate.",
            "Métodos derivados de consulta (derived query methods): findByNome, findByStatus, etc.",
            "Camada de Serviço intermediando regras de negócio e chamadas ao repositório."
        ]
    },
    "topico11-protocolo_http": {
        "title": "Tópico 11 - Protocolo HTTP & Semântica REST",
        "category": "Protocolo de Rede",
        "description": "Pilhas de rede, estrutura de requisição/resposta HTTP, semântica de métodos e códigos de status.",
        "key_points": [
            "Estrutura da requisição HTTP: Linha de comando (Método + URI + Versão), Cabeçalhos e Corpo.",
            "Estrutura da resposta HTTP: Linha de status (Versão + Código + Mensagem), Cabeçalhos e Corpo.",
            "Métodos Seguros (Safe): GET, HEAD, OPTIONS (não alteram estado do servidor).",
            "Métodos Idempotentes: GET, HEAD, PUT, DELETE, OPTIONS (múltiplas chamadas idênticas produzem o mesmo efeito final).",
            "Métodos Não-Idempotentes: POST (criação de recursos), PATCH (modificação parcial de recursos).",
            "Códigos de Status Essenciais: 200 OK, 201 Created (deve conter cabeçalho Location), 204 No Content, 400 Bad Request, 401 Unauthorized (sem autenticação), 403 Forbidden (sem permissão), 404 Not Found, 409 Conflict, 422 Unprocessable Entity, 500 Internal Error.",
            "Diferença crucial: 401 = 'Quem é você?' (falha de autenticação); 403 = 'Você não pode fazer isso' (falha de autorização)."
        ]
    },
    "topico12-comunicacao_de_dados": {
        "title": "Tópico 12 - Comunicação de Dados & Serialização",
        "category": "Interoperabilidade",
        "description": "Formatos estruturados para troca de dados entre plataformas heterogêneas, foco em JSON e Jackson.",
        "key_points": [
            "Serialização: objeto em memória -> formato intercambiável (ex.: JSON/bytes).",
            "Desserialização: formato intercambiável -> objeto em memória.",
            "Por que JSON? Leveza, legibilidade humana, compatibilidade universal com a web.",
            "Tipos primitivos no JSON: string, number, boolean, null, object ({}), array ([]).",
            "Biblioteca Jackson no Spring: conversão automática de payloads via HttpMessageConverter."
        ]
    },
    "topico13-design_de_apis": {
        "title": "Tópico 13 - Design de APIs & Contratos",
        "category": "Arquitetura de API",
        "description": "A API como contrato, design de URIs, negociação de conteúdo, versionamento e Problem Details RFC 9457.",
        "key_points": [
            "Design-first vs Code-first: A API é a interface pública e deve ser estável e padronizada.",
            "Design de URIs: Usar substantivos no plural (/services, /contractors), letras minúsculas e kebab-case.",
            "Não usar verbos nas URIs: usar o verbo HTTP para indicar a ação (GET /services e não /getServices).",
            "Hierarquia de sub-recursos: /services/{id}/tools para recursos dependentes.",
            "Negociação de conteúdo: Content-Type (formato que envio) e Accept (formato que espero receber).",
            "Estratégia de versionamento: No caminho da URI (/api/v1/...) ou via headers.",
            "Padronização de Erros: RFC 7807 / RFC 9457 (Problem Details for HTTP APIs) usando application/problem+json.",
            "Campos do Problem Details: type (URI explicativa), title (resumo), status (código HTTP), detail (mensagem amigável), instance (URI da requisição)."
        ]
    },
    "topico14-rest": {
        "title": "Tópico 14 - Arquitetura REST & Richardson Maturity Model",
        "category": "Arquitetura REST",
        "description": "Os 6 princípios fundamentais do REST (Roy Fielding) e níveis de maturidade de Richardson.",
        "key_points": [
            "Os 6 Princípios REST: Cliente-Servidor, Stateless (sem estado guardado no servidor entre requisições), Cacheable, Interface Uniforme, Sistema em Camadas, Código sob Demanda (opcional).",
            "Stateless: cada requisição contém toda a informação necessária para ser processada.",
            "Modelo de Maturidade de Richardson:",
            "  - Nível 0: The Swamp of POX (um único endpoint, tudo via POST/RPC).",
            "  - Nível 1: Recursos (endpoints individuais para recursos, ex.: /produtos, /servicos).",
            "  - Nível 2: Verbos HTTP (uso correto de GET, POST, PUT, DELETE e status codes 200, 201, 404, etc.).",
            "  - Nível 3: HATEOAS (Hypermedia As The Engine Of Application State - links navegáveis na resposta)."
        ]
    },
    "topico15-tratamento_de_dados": {
        "title": "Tópico 15 - Tratamento de Dados: DTOs, Validação, Erros e Paginação",
        "category": "Implementação Prática",
        "description": "Uso de Java Records para DTOs, Bean Validation, Global Exception Handling com ProblemDetail e Paginação Spring Data.",
        "key_points": [
            "DTOs (Data Transfer Objects): Isolam o modelo de domínio (JPA) da API externa. NUNCA expor entidades diretamente no Controller.",
            "Java Records: Estrutura imutável e concisa recomendada para DTOs de Request e Response.",
            "Validação de Entrada: Bean Validation (Jakarta Validation) com @Valid no controller e anotações (@NotNull, @NotBlank, @Size, @Positive, @Email) no DTO.",
            "Tratamento Global de Erros: @RestControllerAdvice com métodos @ExceptionHandler retornando ProblemDetail (RFC 9457).",
            "Paginação e Ordenação: Uso de Pageable e PageRequest.of(page, size, sort) no Controller/Service e retorno de Page<DTO>."
        ]
    },
    "topico16-enterprise_applications": {
        "title": "Tópico 16 - Enterprise Applications & Arquitetura em Camadas",
        "category": "Arquitetura Corporativa",
        "description": "Padrões corporativos (Martin Fowler), isolamento de camadas, transações ACID e concorrência.",
        "key_points": [
            "Conceito de Enterprise Applications: Aplicações que lidam com grandes volumes de dados complexos, concorrência e regras de negócio críticas.",
            "Arquitetura em Camadas (Layered Architecture): Controller (HTTP/Entrada) -> Service (Regras de negócio/Transações) -> Repository (Acesso a dados).",
            "Transações: Uso de @Transactional nos métodos de serviço para garantir atomicidade, consistência, isolamento e durabilidade (ACID).",
            "Concorrência: Controle de concorrência com Optimistic Locking (@Version na entidade) para evitar perdas de atualização (lost updates) em ambientes multiusuário."
        ]
    },
    "topico16-escalabilidade_performance": {
        "title": "Tópico 16 - Escalabilidade & Performance em APIs",
        "category": "Engenharia de Performance",
        "description": "Diferença entre performance e escalabilidade, profiling, aplicações stateless, cache e consultas JPA eficientes.",
        "key_points": [
            "Performance (rapidez/latência de uma requisição) vs Escalabilidade (capacidade de lidar com mais carga aumentando instâncias).",
            "Métricas chave: Latência (p50, p95, p99), Throughput (requisições por segundo) e Consumo de Recursos.",
            "Aplicações Stateless são a chave para escalabilidade horizontal: qualquer instância pode atender qualquer requisição atrás de um Load Balancer.",
            "Otimização no JPA/Hibernate: Evitar o problema de N+1 consultas usando JOIN FETCH no JPQL ou @EntityGraph.",
            "Cache: Cabeçalhos HTTP (Cache-Control, ETag) e cache em memória/Redis (@Cacheable).",
            "Indexação no banco de dados para chaves estrangeiras e colunas usadas em filtros/ordenação."
        ]
    },
    "topico17-seguranca_em_apis": {
        "title": "Tópico 17 - Segurança em APIs com Spring Security & JWT",
        "category": "Segurança",
        "description": "Autenticação vs Autorização, tokens JWT stateless, configuração do Spring Security e mitigação do OWASP Top 10 API.",
        "key_points": [
            "Defesa em Profundidade: Camadas de segurança desde a borda até o dado.",
            "Identificação (quem diz ser) -> Autenticação (prova com credenciais) -> Autorização (permissão para executar a ação).",
            "Diferença entre 401 (não autenticado) e 403 (autenticado, mas proibido para aquela Role).",
            "Autenticação Stateless com JWT: Header (alg), Payload (claims), Signature (HMAC-SHA256). O servidor não guarda sessão na memória.",
            "Spring Security 7.x: SecurityFilterChain configurado como STATELESS, desabilitando CSRF (pois não usamos cookies/sessão de navegador) e configurando CORS explicitamente.",
            "Filtro JWT (OncePerRequestFilter): intercepta a requisição, valida o token do cabeçalho 'Authorization: Bearer <token>' e autentica no SecurityContextHolder.",
            "Armazenamento seguro de senhas: Uso obrigatório de BCryptPasswordEncoder.",
            "OWASP API Top 10: Prevenção contra BOLA (Broken Object Level Authorization), Broken Authentication, Mass Assignment e BFLA."
        ]
    }
}


def main():
    if not CACHE_FILE.exists():
        print("Cache não encontrado. Execute search_pdfs.py primeiro.")
        return

    with open(CACHE_FILE, "r", encoding="utf-8") as fp:
        index = json.load(fp)

    index_markdown = []
    index_markdown.append("# 📚 Índice Geral de Tópicos e Diretrizes de Arquitetura (/pdfs)\n")
    index_markdown.append("Base de conhecimento extraída dos slides da disciplina de **Backend - Professor Ramon Venson (SATC 2026.2)**.\n")
    index_markdown.append("Essas diretrizes governam a arquitetura, padrões de projeto, segurança e código da aplicação **Pião Plus**.\n\n")
    index_markdown.append("| Tópico | Categoria | Descrição | Slides | Link |\n")
    index_markdown.append("| :--- | :--- | :--- | :---: | :--- |\n")

    for topic_key, meta in TOPIC_METADATA.items():
        pdf_data = index.get(topic_key, {})
        total_pages = pdf_data.get("total_pages", 0)
        ref_filename = f"{topic_key}.md"
        ref_path = REFERENCES_DIR / ref_filename

        index_markdown.append(f"| **{topic_key}** | {meta['category']} | {meta['description']} | {total_pages} | [{ref_filename}](./{ref_filename}) |\n")

        # Gerar o arquivo individual de referência detalhada
        content = []
        content.append(f"# {meta['title']}\n")
        content.append(f"**Categoria:** {meta['category']}  ")
        content.append(f"**Arquivo Original:** `{topic_key}.pdf` ({total_pages} slides)  \n")
        content.append(f"## 🎯 Visão Geral\n{meta['description']}\n")
        content.append("## 📌 Diretrizes e Boas Práticas do Tópico\n")
        for pt in meta["key_points"]:
            content.append(f"- {pt}")
        content.append("\n## 💻 Aplicação Prática no Projeto Pião Plus\n")

        # Detalhes específicos de aplicação no projeto
        if "spring_web" in topic_key:
            content.append("""- Seguir a separação estrita de pacotes: `com.backend.trabalhofinal.controller`, `.service`, `.repository`, `.model`, `.dto`, `.config`, `.exception`.
- Usar injeção de dependência via construtor com Lombok (`@RequiredArgsConstructor`) ou construtor explícito.
- Endpoints REST devem sempre retornar `ResponseEntity<T>` com status HTTP apropriado.
""")
        elif "persistencia" in topic_key:
            content.append("""- Entidades de banco (`Tool`, `Contractor`, `Worker`, `Service`) mapeadas com JPA e Hibernate.
- Repositórios estendem `JpaRepository<T, UUID>`.
- Métodos do repositório devem ser consultados antes de criar queries manuais.
""")
        elif "protocolo_http" in topic_key:
            content.append("""- `POST /api/v1/services` retorna `201 Created` com header `Location`.
- `DELETE /api/v1/...` retorna `204 No Content`.
- Erros de validação retornam `400 Bad Request` ou `422 Unprocessable Entity`.
- Falta de token JWT retorna `401 Unauthorized`; papel inválido retorna `403 Forbidden`.
""")
        elif "comunicacao" in topic_key:
            content.append("""- Utilizar JSON para todas as comunicações REST.
- Nomenclatura em JSON em camelCase.
- Serialização gerenciada pelo Jackson com suporte a Java 8 Date/Time e Java Records.
""")
        elif "design_de_apis" in topic_key:
            content.append("""- URIs no plural e kebab-case: `/api/v1/services`, `/api/v1/contractors`, `/api/v1/workers`, `/api/v1/tools`.
- Evitar verbos na URI (ex.: usar `POST /services/{id}/accept` ou `PATCH /services/{id}/status`, e nunca `/acceptService`).
- Padronizar respostas de erro conforme **RFC 9457 (Problem Details)** usando `application/problem+json`.
- Documentar contratos via OpenAPI (`springdoc-openapi`).
""")
        elif "rest" in topic_key:
            content.append("""- Arquitetura estritamente **Stateless** (nenhum estado do cliente mantido em sessão no servidor).
- Alcançar o **Nível 2** do Richardson Maturity Model (URIs de recursos bem definidas + métodos HTTP semânticos + status codes corretos).
""")
        elif "tratamento_de_dados" in topic_key:
            content.append("""- **DTOs com Java Records**: Criar DTOs para requests e responses (ex.: `ServiceRequestDTO`, `ServiceResponseDTO`). NUNCA expor entidades JPA diretamente.
- **Validação com Bean Validation**: Anotar DTOs com `@NotBlank`, `@NotNull`, `@Positive`, etc., e validar no controller com `@Valid`.
- **Global Exception Handler**: Classe `@RestControllerAdvice` tratando `MethodArgumentNotValidException`, `ResourceNotFoundException`, `DataConflictException` e retornando `ProblemDetail`.
- **Paginação e Ordenação**: Endpoints de listagem devem aceitar `Pageable` e retornar `Page<DTO>`.
""")
        elif "enterprise_applications" in topic_key:
            content.append("""- Camada de serviço (`@Service`) encapsula 100% da regra de negócio e orquestração de transações.
- Métodos que modificam dados devem ser anotados com `@Transactional`.
- Controle de concorrência com `@Version` (Optimistic Locking) no aceite de serviços por trabalhadores rurais para evitar que dois trabalhadores aceitem a mesma vaga simultaneamente.
""")
        elif "escalabilidade" in topic_key:
            content.append("""- Aplicação preparada para escalar horizontalmente sem persistência de sessão.
- **Evitar N+1 Queries**: Utilizar `@EntityGraph` ou `JOIN FETCH` nas consultas de `Service` que carregam `Tool` e `Contractor`.
- Utilizar paginação em todos os endpoints de busca para evitar sobrecarga de memória (OWASP API4).
""")
        elif "seguranca" in topic_key:
            content.append("""- **Spring Security 7.x**: `SecurityFilterChain` stateless com proteção CSRF desabilitada (adequado para APIs REST baseadas em token).
- **JWT com JJWT 0.12.6**: Autenticação com cabeçalho `Authorization: Bearer <token>`.
- **RBAC**: Permissões baseadas em papéis (`ROLE_CONTRACTOR`, `ROLE_WORKER`, `ROLE_ADMIN`) utilizando `@PreAuthorize`.
- **Criptografia de Senhas**: `BCryptPasswordEncoder` para hash seguro das senhas dos usuários.
- **OWASP API Security**: Validação rigorosa de BOLA (impedir que um contratante altere serviço de outro).
""")

        content.append("\n## 🔍 Destaques dos Slides Originais\n")
        # Incluir resumo das páginas do PDF
        if pdf_data.get("pages"):
            content.append("Amostra do conteúdo dos slides:\n")
            for p_idx, page in enumerate(pdf_data["pages"][:10], 1):
                clean_lines = [l.strip() for l in page.splitlines() if l.strip() and "SATC" not in l and not l.strip().isdigit()]
                if clean_lines:
                    content.append(f"### Slide {p_idx}: {clean_lines[0]}")
                    content.append("```text")
                    content.append("\n".join(clean_lines[1:8]))
                    content.append("```\n")

        with open(ref_path, "w", encoding="utf-8") as fp:
            fp.write("\n".join(content))

    with open(REFERENCES_DIR / "index.md", "w", encoding="utf-8") as fp:
        fp.write("".join(index_markdown))

    print(f"Geração de referências concluída em {REFERENCES_DIR}!")


if __name__ == "__main__":
    main()

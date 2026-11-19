# 🤖 Agent Guidelines — Pião Plus Backend

Este arquivo define as diretrizes para agentes que atuam no repositório **Pião Plus**.

> **Nota:** As diretrizes completas e detalhadas da disciplina de Backend (SATC 2026.2) estão documentadas em [AGENTS.md](./AGENTS.md) e na skill [.agents/skills/pdf-knowledge-base/](./.agents/skills/pdf-knowledge-base/SKILL.md).

---

## 📌 Resumo Rápido para o Agente

1. **Base Oficial:** Todos os padrões de código, arquitetura, design de APIs, DTOs e segurança derivam dos 10 PDFs de slides em `/pdfs`.
2. **Skill de Consulta:** Utilize a ferramenta CLI instalada em `.agents/skills/pdf-knowledge-base/scripts/search_pdfs.py` para buscar termos e regras nos slides.
3. **Padrão de Código:**
   - Classes, métodos, variáveis e banco de dados: **Inglês**.
   - Mensagens de negócio e validação: **Português**.
   - DTOs: Sempre em **Java Records** (nunca expor entidades `@Entity`).
   - Validações: **Bean Validation** declarativo (`@Valid`, `@NotBlank`, etc.).
   - Erros: **Problem Details RFC 9457** via `@RestControllerAdvice`.
   - Segurança: **Spring Security 7.x stateless + JWT** (JJWT 0.12.6).
   - Concorrência: **Optimistic Locking** com `@Version` no aceite de serviços.

Para mais detalhes, consulte o arquivo [AGENTS.md](./AGENTS.md).

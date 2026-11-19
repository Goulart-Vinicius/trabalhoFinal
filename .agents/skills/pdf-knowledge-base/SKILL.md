---
name: pdf-knowledge-base
description: >-
  Vasculha, consulta e aplica as diretrizes arquiteturais, padrões e boas práticas
  extraídas dos PDFs em /pdfs (Disciplina de Backend - Professor Ramon Venson, SATC 2026.2).
  Use esta skill sempre que for desenvolver, arquitetar, refatorar ou validar recursos do
  projeto Pião Plus (Spring Boot 4.x / Java 27), incluindo controladores REST, DTOs em Records,
  Bean Validation, tratamento global de erros (Problem Details RFC 9457), persistência JPA,
  otimização de consultas (evitar N+1), autenticação stateless JWT e controle de concorrência.
---

# 📚 Skill: Base de Conhecimento dos PDFs (/pdfs)

Esta skill permite vasculhar todos os 10 arquivos PDF de slides localizados em `/pdfs` (ou `./pdfs`) e utilizá-los como a **fonte oficial de diretrizes de arquitetura, padrões e código** para o projeto **Pião Plus**.

## 🛠️ Ferramentas Disponíveis

A skill fornece um utilitário CLI em Python com índice em cache ultrarrápido para busca em tempo real:

*   **Script de Busca:** [search_pdfs.py](./scripts/search_pdfs.py)
*   **Gerador de Referências:** [extract_all_topics.py](./scripts/extract_all_topics.py)
*   **Índice Geral de Referências:** [references/index.md](./references/index.md)

### Como Usar a CLI de Busca

Execute o script de busca diretamente a partir da raiz do projeto:

```bash
# 1. Listar todos os tópicos e quantidade de slides
python3 .agents/skills/pdf-knowledge-base/scripts/search_pdfs.py --list

# 2. Buscar por palavra-chave em todos os PDFs
python3 .agents/skills/pdf-knowledge-base/scripts/search_pdfs.py --query "ProblemDetail"
python3 .agents/skills/pdf-knowledge-base/scripts/search_pdfs.py --query "record DTO"
python3 .agents/skills/pdf-knowledge-base/scripts/search_pdfs.py --query "JWT SecurityFilterChain"

# 3. Filtrar busca por um tópico específico (ex.: tópico 15 ou segurança)
python3 .agents/skills/pdf-knowledge-base/scripts/search_pdfs.py --query "validação" --topic "15"
python3 .agents/skills/pdf-knowledge-base/scripts/search_pdfs.py --query "BCrypt" --topic "seguranca"

# 4. Exibir o conteúdo completo de um slide específico (tópico e número da página)
python3 .agents/skills/pdf-knowledge-base/scripts/search_pdfs.py --show 15 29
```

---

## 🗺️ Mapa de Tópicos e Camadas do Projeto

Consulte os resumos e diretrizes detalhadas de cada tópico nos arquivos de referência:

| Tópico | Assunto | Camada / Impacto no Projeto | Referência |
| :--- | :--- | :--- | :--- |
| **09** | **Spring Web** | Configuração do projeto, `@RestController`, injeção de dependência via construtor | [topico09-spring_web.md](./references/topico09-spring_web.md) |
| **10** | **Persistência de Dados** | Modelos JPA (`@Entity`), Repositórios `JpaRepository`, Service layer | [topico10-persistencia_de_dados.md](./references/topico10-persistencia_de_dados.md) |
| **11** | **Protocolo HTTP** | Semântica de métodos (seguros/idempotentes), códigos de status (201 com `Location`, 204, 401 vs 403, 409) | [topico11-protocolo_http.md](./references/topico11-protocolo_http.md) |
| **12** | **Comunicação de Dados** | Formato JSON, serialização/desserialização com Jackson | [topico12-comunicacao_de_dados.md](./references/topico12-comunicacao_de_dados.md) |
| **13** | **Design de APIs** | Contratos de API, URIs no plural e kebab-case (sem verbos), Problem Details (RFC 9457), versionamento `/api/v1/` | [topico13-design_de_apis.md](./references/topico13-design_de_apis.md) |
| **14** | **Arquitetura REST** | Princípios REST (Stateless, Client-Server), Richardson Maturity Model (Nível 2) | [topico14-rest.md](./references/topico14-rest.md) |
| **15** | **Tratamento de Dados** | **DTOs com Java Records**, Bean Validation (`@Valid`, `@NotBlank`), `@RestControllerAdvice`, paginação com `Pageable` | [topico15-tratamento_de_dados.md](./references/topico15-tratamento_de_dados.md) |
| **16** | **Enterprise Applications** | Arquitetura em camadas, transações com `@Transactional`, controle de concorrência com `@Version` | [topico16-enterprise_applications.md](./references/topico16-enterprise_applications.md) |
| **16 (Perf)**| **Escalabilidade & Performance**| Arquitetura stateless, eliminação do problema N+1 com `@EntityGraph` ou `JOIN FETCH`, métricas e percentis | [topico16-escalabilidade_performance.md](./references/topico16-escalabilidade_performance.md) |
| **17** | **Segurança em APIs** | **Spring Security 7.x** stateless, autenticação JWT (JJWT 0.12.6), RBAC (`@PreAuthorize`), OWASP API Top 10 | [topico17-seguranca_em_apis.md](./references/topico17-seguranca_em_apis.md) |

---

## 📋 Checklist de Conformidade com os Slides

Ao implementar qualquer funcionalidade no projeto, verifique os seguintes itens:

### 1. Controladores e Endpoints REST (Tópicos 09, 11, 13, 14)
- [ ] URIs seguem padrão `/api/v1/{recursos}` em plural e kebab-case (ex.: `/api/v1/services`, `/api/v1/contractors`).
- [ ] Nunca colocar verbos na URI (ex.: usar `POST /api/v1/services/{id}/accept` e não `/api/v1/acceptService`).
- [ ] `POST` de criação retorna status `201 Created` com cabeçalho `Location` apontando para o recurso criado.
- [ ] `DELETE` com sucesso retorna status `204 No Content`.
- [ ] `GET` de lista com filtros e paginação recebe `Pageable` e retorna `Page<ResponseDTO>`.

### 2. DTOs e Validação (Tópico 15)
- [ ] DTOs de entrada e saída implementados como **Java Records** (`public record ServiceRequestDTO(...)`).
- [ ] NUNCA expor nem receber entidades JPA (`@Entity`) diretamente nos métodos do `@RestController`.
- [ ] DTOs de entrada anotados com validações declarativas do Bean Validation (`@NotBlank`, `@NotNull`, `@Positive`, etc.).
- [ ] Parâmetros de `@RequestBody` no controller validados com `@Valid`.

### 3. Tratamento de Exceções (Tópicos 13, 15)
- [ ] Exceções capturadas por `@RestControllerAdvice`.
- [ ] Respostas de erro formatadas estritamente de acordo com a **RFC 9457 (Problem Details)** utilizando `ProblemDetail` do Spring Boot com `Content-Type: application/problem+json`.
- [ ] Status HTTP semanticamente corretos:
  - `400 Bad Request` ou `422 Unprocessable Entity` para erros de validação de payload.
  - `401 Unauthorized` para requisição não autenticada ou token JWT expirado/inválido.
  - `403 Forbidden` para usuário autenticado sem a permissão/role necessária.
  - `404 Not Found` para recurso não encontrado.
  - `409 Conflict` para violações de estado ou concorrência (ex.: vaga de serviço já ocupada).

### 4. Camada de Serviço e Persistência (Tópicos 10, 16, 16-Perf)
- [ ] Toda a regra de negócio e lógica de aplicação reside exclusivamente na camada de serviço (`@Service`).
- [ ] Injeção de dependências realizada via construtor (preferencialmente com `@RequiredArgsConstructor` do Lombok).
- [ ] Operações de escrita anotadas com `@Transactional`.
- [ ] Controle de concorrência com `@Version` (Optimistic Locking) no aceite de serviços concorrentes (Carta-Desafio).
- [ ] Consultas JPA otimizadas para evitar o problema de N+1 consultas (usar `@EntityGraph` ou `JOIN FETCH` ao carregar relacionamentos `EAGER`/`LAZY`).

### 5. Segurança e Autenticação (Tópico 17)
- [ ] Arquitetura 100% Stateless: sessão `SessionCreationPolicy.STATELESS`.
- [ ] CSRF desabilitado (segurança baseada em bearer tokens).
- [ ] Filtro customizado `JwtAuthenticationFilter` extraindo e validando o token do cabeçalho `Authorization: Bearer <token>`.
- [ ] Senhas de usuários salvas exclusivamente com hash `BCryptPasswordEncoder`.
- [ ] Autorização granular com RBAC (`@PreAuthorize("hasRole('CONTRACTOR')")`, etc.).
- [ ] Proteção contra OWASP API1 (BOLA): garantir que o usuário logado só altere seus próprios recursos.

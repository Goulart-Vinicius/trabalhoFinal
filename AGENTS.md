# 🤖 AGENTS.md — Diretrizes do Agente para o Projeto Pião Plus

Bem-vindo ao projeto **Pião Plus** (Trabalho Final da Disciplina de **Backend - Professor Ramon Venson, SATC 2026.2**).

Este arquivo define o comportamento, padrões arquiteturais, regras de codificação e diretrizes obrigatórias para qualquer agente de IA ou desenvolvedor atuando neste repositório.

---

## 🧭 Fonte Oficial da Verdade: Base de Conhecimento em `/pdfs`

A arquitetura, as boas práticas e os critérios de avaliação deste projeto são **estritamente baseados nos 10 tópicos de slides** contidos na pasta `/pdfs`:

1. `topico09-spring_web.pdf`: Spring Boot, injeção de dependências e controladores REST.
2. `topico10-persistencia_de_dados.pdf`: Persistência JPA, Hibernate e repositórios Spring Data.
3. `topico11-protocolo_http.pdf`: Semântica HTTP, idempotência e códigos de status.
4. `topico12-comunicacao_de_dados.pdf`: Serialização e comunicação via JSON com Jackson.
5. `topico13-design_de_apis.pdf`: Contratos de API, design de URIs e Problem Details (RFC 9457).
6. `topico14-rest.pdf`: Princípios REST (Stateless) e Modelo de Maturidade de Richardson (Nível 2).
7. `topico15-tratamento_de_dados.pdf`: DTOs com Java Records, Bean Validation, Global Exception Handler e Paginação.
8. `topico16-enterprise_applications.pdf`: Arquitetura em camadas, transações ACID e concorrência.
9. `topico16-escalabilidade_performance.pdf`: Aplicações stateless, eliminação de N+1 consultas JPA e métricas de desempenho.
10. `topico17-seguranca_em_apis.pdf`: Spring Security 7.x, autenticação stateless com JWT (JJWT), RBAC e OWASP API Top 10.

> [!IMPORTANT]
> **Antes de implementar qualquer nova funcionalidade, controlador, serviço, DTO ou configuração de segurança**, consulte a skill instalada em `.agents/skills/pdf-knowledge-base/` ou execute o buscador CLI:
> ```bash
> python3 .agents/skills/pdf-knowledge-base/scripts/search_pdfs.py --query "<termo_de_busca>"
> ```

---

## 📐 Padrões Arquiteturais e Regras de Implementação

### 1. Padrão de Nomenclatura e Idioma
- **Código em Inglês**: Todas as classes, interfaces, métodos, variáveis, enums, DTOs, entidades e tabelas de banco de dados devem ser obrigatoriamente nomeados em **Inglês** (ex.: `Contractor`, `ServiceOrder`, `WorkerRepository`, `ToolCategory`).
- **Mensagens e Documentação em Português**: Mensagens de erro para o usuário final, mensagens de validação (`@NotBlank(message = "...")`) e documentação de negócio permanecem em **Português**.

### 2. Arquitetura em Camadas (Layered Architecture)
O projeto segue separação estrita de responsabilidades:
- `com.backend.trabalhofinal.controller`: Camada de apresentação REST. Apenas mapeia rotas HTTP, valida dados de entrada com `@Valid`, delega para a camada de serviço e retorna `ResponseEntity<DTO>`.
- `com.backend.trabalhofinal.service`: Camada de regras de negócio e transações. Contém 100% da lógica de negócio e manipulação de entidades. Métodos que alteram dados devem ser anotados com `@Transactional`.
- `com.backend.trabalhofinal.repository`: Interfaces Spring Data JPA (`JpaRepository<Entity, UUID>`).
- `com.backend.trabalhofinal.model`: Entidades JPA (`@Entity`) e enums de domínio.
- `com.backend.trabalhofinal.dto`: **Java Records** representando dados de entrada e saída da API.
- `com.backend.trabalhofinal.exception`: Exceções de domínio customizadas e `@RestControllerAdvice` global.
- `com.backend.trabalhofinal.config`: Configurações de infraestrutura (Spring Security, CORS, etc.).

### 3. DTOs e Bean Validation (Tópico 15)
- **NUNCA expor entidades JPA diretamente nos controladores**. Nem como parâmetro de entrada (`@RequestBody`), nem como retorno de método.
- Utilize **Java Records** para todos os DTOs (ex.: `ServiceRequestDTO`, `ServiceResponseDTO`).
- Validação declarativa obrigatória nos DTOs de entrada (`@NotBlank`, `@NotNull`, `@Positive`, `@Email`, etc.).
- Nos controladores, todo `@RequestBody` deve ser precedido por `@Valid`.

### 4. Design de URIs e Semântica HTTP (Tópicos 11, 13, 14)
- **Design de URIs**: Substantivos no plural e kebab-case (ex.: `/api/v1/services`, `/api/v1/contractors`, `/api/v1/tools`).
- **Sem verbos nas URIs**: A ação é indicada pelo verbo HTTP (`POST /api/v1/services` para criar, `POST /api/v1/services/{id}/accept` para sub-ações ou transições de estado).
- **Códigos de Status**:
  - `POST` de criação: Retorna `201 Created` com cabeçalho `Location` apontando para o recurso criado.
  - `DELETE` com sucesso: Retorna `204 No Content`.
  - `GET` com sucesso: Retorna `200 OK`.
  - Validação inválida: Retorna `400 Bad Request` ou `422 Unprocessable Entity`.
  - Falha de autenticação: Retorna `401 Unauthorized`.
  - Falha de autorização (papel insuficiente): Retorna `403 Forbidden`.
  - Recurso não encontrado: Retorna `404 Not Found`.
  - Conflito de estado ou concorrência: Retorna `409 Conflict`.

### 5. Tratamento de Exceções com Problem Details RFC 9457 (Tópicos 13, 15)
- Toda exceção tratada no `@RestControllerAdvice` deve retornar uma instância de `org.springframework.http.ProblemDetail` com `Content-Type: application/problem+json`.
- A resposta de erro deve incluir `type`, `title`, `status`, `detail`, `instance` e propriedades adicionais (como `timestamp`).

### 6. Persistência, Concorrência e Performance (Tópicos 10, 16, 16-Perf)
- **Injeção de Dependências**: Usar injeção via construtor (preferencialmente `@RequiredArgsConstructor` do Lombok) com atributos `private final`.
- **Prevenção de N+1 Queries**: Ao carregar relacionamentos em listas, utilize `@EntityGraph` ou consultas JPQL com `JOIN FETCH`.
- **Controle de Concorrência (Carta-Desafio)**: Implementar **Optimistic Locking** através da anotação `@Version` na entidade `Service` para garantir que apenas um trabalhador rural consiga aceitar uma vaga concorrente de serviço simultâneo.
- **Paginação e Ordenação**: Endpoints de listagem pública devem aceitar `Pageable` e retornar `Page<DTO>`.

### 7. Segurança com Spring Security e JWT (Tópico 17)
- Aplicação estritamente **Stateless** (`SessionCreationPolicy.STATELESS`).
- CSRF desabilitado (segurança baseada em token Bearer).
- Filtro `JwtAuthenticationFilter` para interceptar requisições e autenticar no `SecurityContextHolder`.
- Senhas protegidas com `BCryptPasswordEncoder`.
- Autorização baseada em papéis com `@PreAuthorize("hasRole('CONTRACTOR')")`, etc.
- Mitigação contra OWASP API Top 10 (especialmente validação de propriedade do recurso — BOLA).

---

## 🛠️ Como o Agente Deve Usar a Skill dos PDFs

A skill `pdf-knowledge-base` está registrada no projeto. Para consultar informações detalhadas:
- **Resumos dos tópicos:** Leia diretamente os arquivos em `.agents/skills/pdf-knowledge-base/references/`.
- **Busca em texto integral:** Execute `.agents/skills/pdf-knowledge-base/scripts/search_pdfs.py --query "<termo>"`.
- **Checklist de validação:** Consulte o checklist em `.agents/skills/pdf-knowledge-base/SKILL.md`.

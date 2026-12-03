# 🌾 Pião Plus — Plataforma de Contratação Sob Demanda para Lavouras

![Java](https://img.shields.io/badge/Java-27-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-4.1.2-6DB33F?style=for-the-badge&logo=spring-boot&logoColor=white)
![Spring Security](https://img.shields.io/badge/Spring_Security-7.1.2-6DB33F?style=for-the-badge&logo=spring-security&logoColor=white)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-16_Alpine-316192?style=for-the-badge&logo=postgresql&logoColor=white)
![Docker](https://img.shields.io/badge/Docker-Docker_Compose-2496ED?style=for-the-badge&logo=docker&logoColor=white)
![H2 Database](https://img.shields.io/badge/H2_Database-2.4-004088?style=for-the-badge&logo=hibernate&logoColor=white)
![JWT](https://img.shields.io/badge/JWT-JJWT_0.12.6-000000?style=for-the-badge&logo=json-web-tokens&logoColor=white)

---

## 📌 Sumário

1. [Descrição do Projeto, Tema, Aplicação e Integrantes](#1-descrição-do-projeto-tema-aplicação-e-integrantes)
2. [Tecnologias Utilizadas](#2-tecnologias-utilizadas)
3. [Diagrama UML com Entidades e Relacionamentos](#3-diagrama-uml-com-entidades-e-relacionamentos)
4. [Descrição das Entidades e Relacionamentos](#4-descrição-das-entidades-e-relacionamentos)
5. [Descrição dos DTOs de Entrada e Saída](#5-descrição-dos-dtos-de-entrada-e-saída)
6. [Validação de Dados e Tratamento de Erros HTTP](#6-validação-de-dados-e-tratamento-de-erros-http)
7. [Paginação, Filtros e Ordenação](#7-paginação-filtros-e-ordenação)
8. [Regra de Negócio: Matching e Aceite Concorrente de Serviços](#8-regra-de-negócio-matching-e-aceite-concorrente-de-serviços)
9. [Instruções para Executar o Projeto Localmente](#9-instruções-para-executar-o-projeto-localmente)
10. [Carta-Desafio: Cache de Vagas Disponíveis](#10-carta-desafio-cache-de-vagas-disponíveis)

---

## 1. Descrição do Projeto, Tema, Aplicação e Integrantes

### 1.1 Tema e Contexto
O agronegócio enfrenta gargalos históricos na alocação de mão de obra temporária e qualificada para atividades sazonais (colheita, poda, capina, pulverização e preparo de solo). Produtores rurais sofrem com a escassez repentina de trabalhadores em momentos críticos da safra, enquanto trabalhadores rurais autônomos (conhecidos popularmente no campo como "piões" ou diaristas) encontram barreiras para encontrar oportunidades contínuas e seguras.

### 1.2 A Aplicação (Pião Plus)
O **Pião Plus** é uma plataforma digital que funciona como um marketplace de serviços agrícolas sob demanda (*modelo "estilo Uber" para o campo*). A aplicação conecta **Contratantes** (produtores rurais, cooperativas e administradores de fazendas) a **Contratados** (trabalhadores rurais diaristas e prestadores de serviço), permitindo:
- Cadastro e publicação de demandas de serviço com requisitos detalhados e datas de execução;
- Associação de **Ferramentas** necessárias para a lida, distinguindo ferramentas fornecidas pela fazenda ou exigidas do prestador;
- Aceite e alocação de serviço em tempo real com controle de concorrência;
- Acompanhamento do ciclo de vida da ordem de serviço (`PENDENTE` ➔ `ACEITO` ➔ `EM_ANDAMENTO` ➔ `CONCLUIDO` / `CANCELADO`);
- Avaliação mútua e histórico de pontualidade e desempenho.

### 1.3 Integrantes e Papéis

| Nome | E-mail | Papel / Responsabilidades |
| :--- | :--- | :--- |
| **Vinícius A. Goulart** | `goulart.vag@outlook.com` | Arquiteto de Software, Engenheiro Backend (Modelagem de Domínio, Segurança com JWT e APIs RESTful) |
| **Zaymã Kinsiona** | — | Engenheiro Backend e de Banco de Dados (Modelagem Relacional, Persistência de Dados, Implementação de Regras de Negócio e Controle de Integridade dos Dados) |
| **Mateus Figueredo** | — | Engenheiro Backend (Desenvolvimento de Endpoints, Validação de Dados, Tratamento de Exceções, Testes de Integração e Documentação da API) |

---

## 2. Tecnologias Utilizadas

| Tecnologia | Versão | Finalidade no Projeto |
| :--- | :--- | :--- |
| **Java JDK** | 27 (OpenJDK) | Linguagem de programação moderna, com suporte a Virtual Threads e Pattern Matching |
| **Spring Boot** | 4.1.2 | Framework base para inicialização, injeção de dependências e microsserviço |
| **Spring Web MVC** | 7.0.10 | Criação dos controladores REST, roteamento e serialização/desserialização JSON |
| **Spring Data JPA** | 4.1.2 | Camada de persistência, abstração de repositórios e consultas derivadas |
| **Hibernate ORM** | 7.4.13 | Mecanismo de mapeamento objeto-relacional (ORM) e validação de schema DDL |
| **Spring Security** | 7.1.2 | Segurança, interceptação de requisições, CORS e proteção CSRF stateless |
| **JJWT (io.jsonwebtoken)** | 0.12.6 | Geração, assinatura criptográfica (HMAC-SHA256) e validação de tokens JWT |
| **Hibernate Validator** | 9.x | Validação declarativa de integridade de dados (JSR-380 / Bean Validation) |
| **PostgreSQL** | 16 (Alpine) / Driver 42.7.14 | Banco de dados relacional principal da aplicação |
| **Docker & Docker Compose** | Compose v2+ | Orquestração do container do PostgreSQL local com persistência em volume |
| **H2 Database** | 2.4.240 | Banco em memória para execução rápida e isolada da suíte de testes automatizados |
| **Project Lombok** | 1.18.48 | Redução de código boilerplate (getters, setters, builders, construtores) |
| **Apache Maven** | 3.10.1 (mvnw) | Gerenciador de dependências e automação de build do projeto |

---

## 3. Diagrama UML com Entidades e Relacionamentos

> **Padrão de Código:** Todas as classes, interfaces, atributos, métodos, enums, DTOs e tabelas do banco de dados seguem a nomenclatura em **Inglês**.

```mermaid
classDiagram
    class Contractor {
        +Long id
        +String name
        +String email
        +String password
        +String taxId
        +String phone
        +String propertyName
        +String location
        +Double rating
        +LocalDateTime createdAt
    }

    class Worker {
        +Long id
        +String name
        +String email
        +String password
        +String taxId
        +String phone
        +String specialties
        +BigDecimal dailyRate
        +Boolean available
        +Double rating
        +LocalDateTime createdAt
    }

    class Service {
        +Long id
        +String title
        +String description
        +String cropType
        +ServiceType serviceType
        +BigDecimal amount
        +LocalDate startDate
        +LocalDate endDate
        +ServiceStatus status
        +Integer version
        +LocalDateTime createdAt
        +LocalDateTime updatedAt
    }

    class Tool {
        +Long id
        +String name
        +String description
        +ToolCategory category
        +ToolOrigin defaultOrigin
    }

    class ServiceStatus {
        <<enumeration>>
        PENDING
        ACCEPTED
        IN_PROGRESS
        COMPLETED
        CANCELLED
    }

    class ServiceType {
        <<enumeration>>
        HARVEST
        WEEDING
        SPRAYING
        PRUNING
        PLANTING
        FENCE_MAINTENANCE
    }

    class ToolCategory {
        <<enumeration>>
        MANUAL
        MOTORIZED
        PPE
        TRACTION
    }

    class ToolOrigin {
        <<enumeration>>
        PROVIDED_BY_CONTRACTOR
        REQUIRED_FROM_WORKER
    }

    Contractor "1" --> "0..*" Service : publishes / hires
    Worker "0..1" --> "0..*" Service : takes / executes
    Service "0..*" <--> "0..*" Tool : requires
    Worker "0..*" <--> "0..*" Tool : owns
    Service ..> ServiceStatus
    Service ..> ServiceType
    Tool ..> ToolCategory
    Tool ..> ToolOrigin
```

### Diagrama Entidade-Relacionamento (ERD)

```mermaid
erDiagram
    CONTRACTORS ||--o{ SERVICES : "publishes"
    WORKERS ||--o{ SERVICES : "executes"
    SERVICES }|--|{ SERVICE_TOOLS : "requires"
    TOOLS ||--o{ SERVICE_TOOLS : "is_part_of"
    WORKERS }|--|{ WORKER_TOOLS : "owns"
    TOOLS ||--o{ WORKER_TOOLS : "belongs_to"

    CONTRACTORS {
        bigint id PK
        varchar name
        varchar email UK
        varchar password
        varchar tax_id UK
        varchar phone
        varchar property_name
        varchar location
        numeric rating
        timestamp created_at
    }

    WORKERS {
        bigint id PK
        varchar name
        varchar email UK
        varchar password
        varchar tax_id UK
        varchar phone
        varchar specialties
        numeric daily_rate
        boolean available
        numeric rating
        timestamp created_at
    }

    SERVICES {
        bigint id PK
        varchar title
        text description
        varchar crop_type
        varchar service_type
        numeric amount
        date start_date
        date end_date
        varchar status
        int version
        bigint contractor_id FK
        bigint worker_id FK
        timestamp created_at
        timestamp updated_at
    }

    TOOLS {
        bigint id PK
        varchar name
        varchar description
        varchar category
        varchar default_origin
    }

    SERVICE_TOOLS {
        bigint service_id PK,FK
        bigint tool_id PK,FK
    }

    WORKER_TOOLS {
        bigint worker_id PK,FK
        bigint tool_id PK,FK
    }
```

---

## 4. Descrição das Entidades e Relacionamentos

### 4.1 Entidades (Modelo de Domínio)

1. **`Contractor` (Contratante)**: Representa o produtor rural, fazendeiro ou administrador que publica demandas de trabalho temporário. Armazena credenciais seguras, nome da propriedade rural (`propertyName`), localização geográfica (`location`), identificador fiscal (`taxId`) e avaliação média (`rating`).
2. **`Worker` (Contratado / Diarista)**: Representa o trabalhador rural autônomo cadastrado para prestar serviços de diária. Armazena especialidades agrícolas (`specialties`), valor de diária base (`dailyRate`), estado de disponibilidade atual (`available`) e o conjunto de ferramentas próprias que possui (`tools`).
3. **`Service` (Serviço / Demanda na Lavoura)**: Representa a ordem de serviço criada pelo contratante. Define a cultura agrícola (`cropType`), datas de execução (`startDate`, `endDate`), remuneração (`amount`), ferramentas exigidas (`tools`) e controle de concorrência com bloqueio otimista (`version`). Ciclo de vida: `PENDING` ➔ `ACCEPTED` ➔ `IN_PROGRESS` ➔ `COMPLETED` / `CANCELLED`.
4. **`Tool` (Ferramenta / Equipamento)**: Representa os utensílios e equipamentos rurais (ex.: enxada, foice, derriçadeira manual, pulverizador costal, EPIs). Possui categoria (`ToolCategory`) e origem padrão (`ToolOrigin`).

### 4.2 Relacionamentos

- **`Contractor` (1) ➔ (N) `Service`**: Um contratante pode publicar múltiplos serviços agrícolas. Mapeado via chave estrangeira `contractor_id` (`@ManyToOne`).
- **`Worker` (1) ➔ (N) `Service`**: Um trabalhador pode executar múltiplos serviços ao longo do tempo. Quando o serviço está `PENDING`, a chave estrangeira `worker_id` é nula; ao aceitar, é vinculada ao trabalhador.
- **`Service` (N) ⇄ (M) `Tool`**: Um serviço pode exigir múltiplas ferramentas e uma ferramenta pode ser necessária em diversos serviços. Mapeado via tabela associativa `service_tools`.
- **`Worker` (N) ⇄ (M) `Tool`**: O trabalhador rural cadastra em seu perfil as ferramentas que possui, facilitando a filtragem para vagas que exigem ferramentas trazidas pelo prestador. Mapeado via `worker_tools`.

---

## 5. Descrição dos DTOs de Entrada e Saída

A API adota o padrão **Data Transfer Object (DTO)** para desacoplar a camada de persistência (entidades JPA) da camada de transporte HTTP, evitando *overfetching*, *mass assignment* e vazamento de campos sensíveis (como senhas criptografadas). Todas as chaves e propriedades são nomeadas em **Inglês**.

### 5.1 DTOs de Autenticação

#### `LoginRequestDTO` (Entrada)
```json
{
  "email": "farmer@boaesperanca.com",
  "password": "StrongPassword@2026"
}
```

#### `TokenResponseDTO` (Saída)
```json
{
  "type": "Bearer",
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "expiresInMillis": 86400000,
  "email": "farmer@boaesperanca.com",
  "role": "ROLE_CONTRACTOR"
}
```

---

### 5.2 DTOs de Serviço (`Service`)

#### `ServiceCreateDTO` (Entrada — Criação de Demanda)
| Campo | Tipo | Validação | Descrição |
| :--- | :--- | :--- | :--- |
| `title` | String | `@NotBlank`, `@Size(min=5, max=100)` | Título descritivo da atividade |
| `description` | String | `@NotBlank`, `@Size(max=500)` | Detalhes do terreno, jornada e refeição |
| `cropType` | String | `@NotBlank` | Cultura agrícola (ex: Coffee, Soy, Corn) |
| `serviceType` | Enum | `@NotNull` | `HARVEST`, `WEEDING`, `SPRAYING`, etc. |
| `amount` | BigDecimal | `@NotNull`, `@Positive` | Valor total proposto para o serviço |
| `startDate` | LocalDate | `@NotNull`, `@FutureOrPresent` | Data prevista de início da lida |
| `endDate` | LocalDate | `@NotNull` | Data prevista de término da lida |
| `toolIds` | List<Long> | `@NotEmpty` | Lista de IDs das ferramentas requeridas |

**Exemplo de Payload (`POST /api/v1/services`):**
```json
{
  "title": "Arabica Coffee Harvest - Plot 3",
  "description": "Manual harvest of 2 hectares of ripe coffee berries. Lunch provided at farm headquarters.",
  "cropType": "Coffee",
  "serviceType": "HARVEST",
  "amount": 1200.00,
  "startDate": "2026-11-20",
  "endDate": "2026-11-24",
  "toolIds": [1, 2, 4]
}
```

#### `ServiceResponseDTO` (Saída — Detalhe do Serviço)
```json
{
  "id": 42,
  "title": "Arabica Coffee Harvest - Plot 3",
  "description": "Manual harvest of 2 hectares of ripe coffee berries. Lunch provided at farm headquarters.",
  "cropType": "Coffee",
  "serviceType": "HARVEST",
  "amount": 1200.00,
  "startDate": "2026-11-20",
  "endDate": "2026-11-24",
  "status": "PENDING",
  "contractor": {
    "id": 10,
    "name": "Fazenda Boa Esperanca",
    "location": "Patrocinio - MG",
    "rating": 4.9
  },
  "worker": null,
  "tools": [
    {
      "id": 1,
      "name": "Harvesting Tarp",
      "category": "MANUAL",
      "defaultOrigin": "PROVIDED_BY_CONTRACTOR"
    },
    {
      "id": 2,
      "name": "Motorized Coffee Harvester",
      "category": "MOTORIZED",
      "defaultOrigin": "REQUIRED_FROM_WORKER"
    }
  ],
  "createdAt": "2026-11-17T15:30:00Z"
}
```

---

### 5.3 DTOs de Trabalhador (`Worker`)

#### `WorkerRequestDTO` (Entrada)
```json
{
  "name": "Sebastiao dos Santos",
  "email": "sebastiao.rural@gmail.com",
  "password": "StrongPassword@2026",
  "taxId": "123.456.789-00",
  "phone": "(34) 99876-5432",
  "specialties": "Coffee harvest, spraying, pruning",
  "dailyRate": 250.00,
  "toolIds": [2, 5]
}
```

#### `WorkerResponseDTO` (Saída)
```json
{
  "id": 7,
  "name": "Sebastiao dos Santos",
  "email": "sebastiao.rural@gmail.com",
  "phone": "(34) 99876-5432",
  "specialties": "Coffee harvest, spraying, pruning",
  "dailyRate": 250.00,
  "available": true,
  "rating": 4.85,
  "totalCompletedServices": 34
}
```

---

## 6. Validação de Dados e Tratamento de Erros HTTP

A API adota o padrão **RFC 7807 (Problem Details for HTTP APIs)** gerenciado globalmente via `@RestControllerAdvice` ([GlobalExceptionHandler.java](file:///home/vini/desenvolvimento/trabalhoFinal/src/main/java/com/backend/trabalhofinal/exception/GlobalExceptionHandler.java)), interceptando exceções de validação (`MethodArgumentNotValidException`), integridade (`DataIntegrityViolationException`), conflitos (`DataConflictException`), recurso não encontrado (`ResourceNotFoundException`) e regras de domínio (`BusinessException`).

### 6.1 Anotações de Validação Utilizadas
- `@NotNull`: Garante que o campo não seja nulo.
- `@NotBlank`: Garante que cadeias de caracteres não sejam nulas nem compostas apenas por espaços.
- `@Size(min, max)`: Limita o tamanho de nomes, títulos e descrições.
- `@Positive`: Valida que valores financeiros ou diárias sejam estritamente maiores que zero.
- `@Email`: Valida o formato sintático do endereço de e-mail.
- `@FutureOrPresent`: Garante que a data inicial do serviço não esteja no passado.

### 6.2 Exemplos de Respostas de Erro

#### 🔴 `400 Bad Request` — Falha na Validação dos Campos (Bean Validation)
Disparado quando os dados enviados na requisição desrespeitam as restrições declaradas no DTO.

```http
HTTP/1.1 400 Bad Request
Content-Type: application/problem+json
```
```json
{
  "type": "https://piao-plus.com/errors/validation-error",
  "title": "Validation Error",
  "status": 400,
  "detail": "One or more fields have invalid values. Please correct them and try again.",
  "timestamp": "2026-11-17T15:35:10Z",
  "errors": [
    {
      "field": "amount",
      "message": "Amount must be greater than zero."
    },
    {
      "field": "startDate",
      "message": "Start date must be today or a future date."
    },
    {
      "field": "title",
      "message": "Title must have at least 5 characters."
    }
  ]
}
```

#### 🔴 `401 Unauthorized` — Token Ausente ou Inválido
Disparado quando a rota exige autenticação e o cabeçalho `Authorization: Bearer <token>` não foi enviado ou expirou.

```http
HTTP/1.1 401 Unauthorized
Content-Type: application/problem+json
```
```json
{
  "type": "https://piao-plus.com/errors/unauthorized",
  "title": "Unauthorized",
  "status": 401,
  "detail": "JWT token is missing, expired, or invalid.",
  "timestamp": "2026-11-17T15:35:15Z"
}
```

#### 🔴 `403 Forbidden` — Permissão Negada (Acesso a Recurso de Outro Usuário)
Disparado quando o usuário autenticado tenta executar uma ação fora de seu escopo (ex.: Worker tentando cancelar serviço de outro Contractor).

```http
HTTP/1.1 403 Forbidden
Content-Type: application/problem+json
```
```json
{
  "type": "https://piao-plus.com/errors/forbidden",
  "title": "Forbidden",
  "status": 403,
  "detail": "You do not have permission to execute this operation.",
  "timestamp": "2026-11-17T15:35:20Z"
}
```

#### 🔴 `404 Not Found` — Recurso Inexistente
Disparado quando o identificador de uma entidade não é localizado no banco de dados.

```http
HTTP/1.1 404 Not Found
Content-Type: application/problem+json
```
```json
{
  "type": "https://piao-plus.com/errors/resource-not-found",
  "title": "Resource Not Found",
  "status": 404,
  "detail": "Service with ID 999 not found.",
  "timestamp": "2026-11-17T15:35:25Z"
}
```

#### 🔴 `409 Conflict` — Violação de Unicidade
Disparado ao tentar cadastrar CPF/taxId ou e-mail já existente na base.

```http
HTTP/1.1 409 Conflict
Content-Type: application/problem+json
```
```json
{
  "type": "https://piao-plus.com/errors/data-conflict",
  "title": "Data Conflict",
  "status": 409,
  "detail": "Tax ID '123.456.789-00' is already registered in the platform.",
  "timestamp": "2026-11-17T15:35:30Z"
}
```

#### 🔴 `422 Unprocessable Entity` — Violação de Regra de Negócio
Disparado quando o formato está correto, mas a operação fere a lógica de negócios da aplicação (`BusinessException`).

```http
HTTP/1.1 422 Unprocessable Entity
Content-Type: application/problem+json
```
```json
{
  "type": "https://piao-plus.com/errors/business-rule-violation",
  "title": "Business Rule Violation",
  "status": 422,
  "detail": "This service cannot be accepted because it has already been taken by another worker.",
  "timestamp": "2026-11-17T15:35:35Z"
}
```

---

## 7. Paginação, Filtros e Ordenação

Para otimizar o tráfego de rede e a performance do banco, as listagens de serviços utilizam a abstração do Spring Data (`Pageable`, `Sort` e `Page<T>`).

### 7.1 Parâmetros Suportados

| Parâmetro | Padrão | Descrição |
| :--- | :--- | :--- |
| `page` | `0` | Índice da página (base 0) |
| `size` | `10` | Quantidade de registros por página |
| `sort` | `id,desc` | Campo e direção de ordenação (ex.: `amount,desc` ou `startDate,asc`) |
| `status` | *(opcional)* | Filtro por status do serviço (`PENDING`, `ACCEPTED`, etc.) |
| `cropType`| *(opcional)* | Filtro por cultura agrícola (ex.: `Coffee`, `Soy`, `Corn`) |
| `minAmount`| *(opcional)*| Filtro por valor mínimo oferecido |
| `maxAmount`| *(opcional)*| Filtro por valor máximo oferecido |

### 7.2 Exemplo de Requisição com Filtros, Paginação e Ordenação

**Requisição (cURL):**
```bash
curl -X GET "http://localhost:8080/api/v1/services?status=PENDING&cropType=Coffee&minAmount=500.00&page=0&size=2&sort=amount,desc" \
  -H "Authorization: Bearer <seu_token_jwt>"
```

**Resposta HTTP 200 OK:**
```json
{
  "content": [
    {
      "id": 14,
      "title": "Mechanized Coffee Harvest - Plot 1",
      "cropType": "Coffee",
      "serviceType": "HARVEST",
      "amount": 2500.00,
      "startDate": "2026-11-25",
      "endDate": "2026-11-30",
      "status": "PENDING",
      "contractorName": "Fazenda Rio Claro",
      "requiredToolsCount": 3
    },
    {
      "id": 12,
      "title": "Manual Coffee Harvest - Plot 2",
      "cropType": "Coffee",
      "serviceType": "HARVEST",
      "amount": 1200.00,
      "startDate": "2026-11-21",
      "endDate": "2026-11-23",
      "status": "PENDING",
      "contractorName": "Sitio Primavera",
      "requiredToolsCount": 2
    }
  ],
  "pageable": {
    "pageNumber": 0,
    "pageSize": 2,
    "sort": {
      "empty": false,
      "sorted": true,
      "unsorted": false
    },
    "offset": 0,
    "paged": true,
    "unpaged": false
  },
  "totalElements": 18,
  "totalPages": 9,
  "last": false,
  "first": true,
  "size": 2,
  "number": 0,
  "numberOfElements": 2,
  "empty": false
}
```

---

## 8. Regra de Negócio: Matching e Aceite Concorrente de Serviços

### 8.1 História de Usuário (User Story)

> **Como** trabalhador rural autônomo (`Worker`),  
> **Quero** visualizar oportunidades de serviços agrícolas abertos (`Service` com status `PENDING`) e aceitar um serviço instantaneamente,  
> **Para que** eu garanta a vaga de trabalho remunerada para as datas especificadas de forma justa e sem risco de duplicidade de alocação.

> **Como** produtor rural (`Contractor`),  
> **Quero** que, no momento em que um trabalhador apto aceitar a minha vaga de colheita, o sistema garanta o fechamento imediato da oportunidade para outros candidatos de forma atômica e consistente,  
> **Para que** eu não tenha dois trabalhadores alocados para o mesmo talhão nem perca o prazo da safra por disputas de concorrência.

---

### 8.2 Critérios de Aceite (BDD / Gherkin)

#### Cenário 1: Aceite de serviço disponível com sucesso
- **Dado** que existe um serviço com ID `42`, status `PENDING` e sem trabalhador vinculado (`worker_id IS NULL`),
- **E** o trabalhador rural "Sebastião" está autenticado com perfil `ROLE_WORKER`,
- **E** "Sebastião" possui disponibilidade nas datas do serviço,
- **Quando** "Sebastião" envia uma requisição `POST /api/v1/services/42/accept`,
- **Então** o sistema altera o status do serviço para `ACCEPTED`,
- **E** vincula o ID de "Sebastião" como `worker_id`,
- **E** retorna o código HTTP `200 OK` com os detalhes da confirmação e dados de contato do contratante.

#### Cenário 2: Tentativa de aceite concorrente (Race Condition / Duplicidade)
- **Dado** que o serviço `42` está `PENDING`,
- **Quando** o trabalhador "Sebastião" e o trabalhador "José" enviam requisições de aceite quase simultâneas,
- **Então** a primeira transação que atingir o banco é confirmada com status `ACCEPTED` (`HTTP 200`),
- **E** a transação subsequente é interceptada pelo controle de concorrência,
- **E** a segunda requisição recebe `HTTP 409 Conflict` ou `HTTP 422 Unprocessable Entity` com a mensagem `"This service has just been accepted by another worker."`.

#### Cenário 3: Validação de ferramentas mandatórias exigidas
- **Dado** que o serviço `42` exige a ferramenta "Motorized Coffee Harvester" com origem `REQUIRED_FROM_WORKER`,
- **E** o trabalhador "Pedro" não possui essa ferramenta cadastrada em seu inventário (`worker_tools`),
- **Quando** "Pedro" tenta aceitar o serviço via `POST /api/v1/services/42/accept`,
- **Então** o sistema rejeita a operação com `HTTP 422 Unprocessable Entity` e mensagem `"Worker does not meet the required tools for this service."`.

---

### 8.3 Implementação Técnica da Concorrência

Para evitar problemas de alocação dupla em cenários de alta demanda:
1. **Controle Otimista de Concorrência (`Optimistic Locking`):** A entidade `Service` possui um atributo anotado com `@Version private Integer version;`. Caso duas transações leiam a mesma versão e tentem atualizar o status para `ACCEPTED`, a segunda falha com `OptimisticLockingFailureException`.
2. **Atualização Atômica via Query Condicional no [ServiceRepository.java](file:///home/vini/desenvolvimento/trabalhoFinal/src/main/java/com/backend/trabalhofinal/repository/ServiceRepository.java):**
   ```java
   @Modifying
   @Query("UPDATE Service s SET s.status = :newStatus, s.worker = :worker " +
          "WHERE s.id = :serviceId AND s.status = :currentStatus")
   int updateStatusAtomically(
       @Param("serviceId") Long serviceId,
       @Param("currentStatus") ServiceStatus currentStatus,
       @Param("newStatus") ServiceStatus newStatus,
       @Param("worker") Worker worker
   );
   ```
   Se o retorno for `0`, significa que o status já havia sido alterado por outra requisição concorrente, disparando imediatamente a `BusinessException` para o cliente.

### 8.4 Endpoints da Carta-Desafio

| Método | Endpoint | Permissão | Descrição |
| :--- | :--- | :--- | :--- |
| `POST` | `/api/v1/services` | `ROLE_CONTRACTOR` | Publica uma nova vaga de serviço na lavoura |
| `GET` | `/api/v1/services/available` | Autenticado | Lista serviços com status `PENDING` (com paginação e filtros) |
| `POST` | `/api/v1/services/{id}/accept` | `ROLE_WORKER` | **Aceite atômico da vaga de serviço** (Desafio) |
| `POST` | `/api/v1/services/{id}/start` | `ROLE_CONTRACTOR` | Confirma o início dos trabalhos (`IN_PROGRESS`) |
| `POST` | `/api/v1/services/{id}/complete`| `ROLE_CONTRACTOR` | Finaliza a lida e libera pagamento/avaliação (`COMPLETED`) |
| `POST` | `/api/v1/services/{id}/cancel`| Ambas as partes | Cancela o serviço com justificativa (`CANCELLED`) |

---

## 9. Instruções para Executar o Projeto Localmente

### 9.1 Pré-requisitos
- **Java JDK 27** (ou JDK 21+ com suporte ao Maven wrapper)
- **Docker** e **Docker Compose**
- **Git**

---

### 9.2 Variáveis de Ambiente Suportadas

O arquivo [application.properties](file:///home/vini/desenvolvimento/trabalhoFinal/src/main/resources/application.properties) conecta por padrão ao container PostgreSQL gerenciado pelo [docker-compose.yml](file:///home/vini/desenvolvimento/trabalhoFinal/docker-compose.yml). As seguintes variáveis de ambiente podem ser customizadas:

| Variável | Valor Padrão | Descrição |
| :--- | :--- | :--- |
| `SERVER_PORT` | `8080` | Porta onde a aplicação Spring Boot responderá |
| `SPRING_DATASOURCE_URL` | `jdbc:postgresql://localhost:5432/piao_plus` | URL de conexão JDBC ao PostgreSQL |
| `SPRING_DATASOURCE_USERNAME` | `postgres` | Usuário do banco de dados |
| `SPRING_DATASOURCE_PASSWORD` | `postgres` | Senha do banco de dados |
| `JWT_SECRET` | *(Chave segura pré-definida de 256 bits)* | Chave secreta HMAC para assinatura dos tokens JWT |
| `JWT_EXPIRATION_MS` | `86400000` (24 horas) | Tempo de expiração do token em milissegundos |

---

### 9.3 Execução com PostgreSQL via Docker Compose (Fluxo Recomendado)

#### 1. Iniciar o container do PostgreSQL:
O arquivo [docker-compose.yml](file:///home/vini/desenvolvimento/trabalhoFinal/docker-compose.yml) inicializa o banco de dados oficial `postgres:16-alpine` com volume persistente:

```bash
docker compose up -d
```

#### 2. Iniciar a aplicação Spring Boot:
Com o banco ativo, execute a aplicação pelo Maven Wrapper:

```bash
./mvnw spring-boot:run
```

A API estará disponível em: **`http://localhost:8080`**

---

### 9.4 Gerenciamento do Container PostgreSQL

O container do projeto é nomeado como `piao_postgres`. Comandos úteis:

```bash
# Verificar se o container está em execução
docker ps --filter "name=piao_postgres"

# Visualizar logs do banco em tempo real
docker compose logs -f postgres

# Acessar o terminal interativo do PostgreSQL (psql)
docker exec -it piao_postgres psql -U postgres -d piao_plus

# Parar o container do banco
docker compose stop

# Reiniciar o container
docker compose up -d

# Parar e remover o container (mantendo os dados do volume)
docker compose down
```

---

### 9.5 Execução dos Testes Automatizados

A suíte de testes unitários e de integração utiliza o arquivo [src/test/resources/application.properties](file:///home/vini/desenvolvimento/trabalhoFinal/src/test/resources/application.properties), que sobe automaticamente uma instância isolada do **H2 Database em memória**, garantindo que os testes rodem sem poluir a base de dados do PostgreSQL e sem depender de conexões externas.

```bash
./mvnw clean test
```

---

### 9.6 Execução Alternativa sem Docker (Modo H2 Total)

Caso deseje executar a aplicação localmente sem utilizar Docker, basta alternar a configuração no [application.properties](file:///home/vini/desenvolvimento/trabalhoFinal/src/main/resources/application.properties):

```properties
# Comente as linhas do PostgreSQL e descomente:
spring.datasource.url=jdbc:h2:mem:piao_plus_db;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=

# H2 Console (http://localhost:8080/h2-console)
spring.h2.console.enabled=true
spring.h2.console.path=/h2-console
```

---

### 9.7 Estrutura de Diretórios do Projeto

```
trabalhoFinal/
├── docker-compose.yml              # Configuração do container PostgreSQL (16-alpine)
├── pom.xml                         # Dependências do Spring Boot 4.1.2 e plugins
├── README.md                       # Documentação técnica completa
└── src/
    ├── main/
    │   ├── java/com/backend/trabalhofinal/
    │   │   ├── config/             # Configurações de Segurança e JPA (SecurityConfig, JpaConfig)
    │   │   ├── controller/         # Controladores REST (Endpoints da API)
    │   │   ├── dto/                # Data Transfer Objects (Request e Response DTOs)
    │   │   ├── exception/          # Tratamento de Exceções RFC 7807 (GlobalExceptionHandler)
    │   │   ├── model/              # Entidades JPA (Contractor, Worker, Service, Tool, Enums)
    │   │   ├── repository/         # Interfaces Spring Data JPA
    │   │   ├── service/            # Regras de Negócio e Casos de Uso
    │   │   └── TrabalhoFinalApplication.java
    │   └── resources/
    │       └── application.properties # Configuração ativa (PostgreSQL)
    └── test/
        ├── java/com/backend/trabalhofinal/
        │   └── TrabalhoFinalApplicationTests.java
        └── resources/
            └── application.properties # Configuração para testes (H2 isolado em memória)
```

---

## 10. Carta-Desafio: Cache de Vagas Disponíveis

A carta de cache complementa a concorrência descrita na seção 8. O endpoint
`GET /api/v1/services/available` utiliza **Spring Cache + Caffeine** (cache local
em memória). Não foi criado outro endpoint.

### Requisitos e implementação

1. **Cache de leitura:** `ServiceOrderService.findAvailable` usa `@Cacheable(sync = true)`.
   A chave padrão (`SimpleKey`) considera **todos os argumentos**: cultura,
   valor mínimo, valor máximo e `Pageable` (página, tamanho e ordenação).
   A segunda chamada com argumentos iguais reutiliza o resultado.
2. **Invalidação:** criar, aceitar e cancelar um serviço agenda a limpeza das
   entradas de `availableServices` **somente após o commit**. A invalidação
   limpa todas as chaves desse cache, pois diferentes filtros/páginas podem ser afetados.
   O aceite atômico existente permanece inalterado.
3. **TTL configurável:** a propriedade
   `app.cache.available-services.ttl=${APP_CACHE_AVAILABLE_SERVICES_TTL:PT60S}`
   define a duração (padrão 60 segundos). O cache mantém no máximo 1000 entradas.
4. **Evidência:** o método de listagem registra `CACHE MISS` sempre que recalcula.
   Uma chamada idêntica durante o TTL não imprime um segundo `CACHE MISS`.
   A invalidação registra `CACHE INVALIDATE`. Os testes verificam *miss*, *hit*,
   diferenças entre chaves, criação, aceite, cancelamento e expiração do TTL.

### Demonstração (ambiente local)

Inicie a API com o perfil `dev`, que usa H2, e execute no PowerShell:

```powershell
.\mvnw.cmd spring-boot:run "-Dspring-boot.run.profiles=dev"
```

Em outro terminal, repita duas vezes a mesma consulta:

```powershell
curl.exe "http://localhost:8080/api/v1/services/available?cropType=Coffee&page=0&size=10"
curl.exe "http://localhost:8080/api/v1/services/available?cropType=Coffee&page=0&size=10"
```

**Resultado esperado:** `CACHE MISS` somente na primeira chamada. Depois,
ao criar ou aceitar uma vaga com autenticação válida, o log registra
`CACHE INVALIDATE`; repetir o GET gera novo `CACHE MISS` e lista atualizada.

Para executar a suíte de testes automatizados:

```powershell
.\mvnw.cmd clean test
```

Os logs e resultados acima descrevem o procedimento de validação; registre
o terminal em execução como evidência para a apresentação.

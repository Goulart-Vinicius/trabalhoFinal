# Tópico 15 - Tratamento de Dados: DTOs, Validação, Erros e Paginação

**Categoria:** Implementação Prática  
**Arquivo Original:** `topico15-tratamento_de_dados.pdf` (43 slides)  

## 🎯 Visão Geral
Uso de Java Records para DTOs, Bean Validation, Global Exception Handling com ProblemDetail e Paginação Spring Data.

## 📌 Diretrizes e Boas Práticas do Tópico

- DTOs (Data Transfer Objects): Isolam o modelo de domínio (JPA) da API externa. NUNCA expor entidades diretamente no Controller.
- Java Records: Estrutura imutável e concisa recomendada para DTOs de Request e Response.
- Validação de Entrada: Bean Validation (Jakarta Validation) com @Valid no controller e anotações (@NotNull, @NotBlank, @Size, @Positive, @Email) no DTO.
- Tratamento Global de Erros: @RestControllerAdvice com métodos @ExceptionHandler retornando ProblemDetail (RFC 9457).
- Paginação e Ordenação: Uso de Pageable e PageRequest.of(page, size, sort) no Controller/Service e retorno de Page<DTO>.

## 💻 Aplicação Prática no Projeto Pião Plus

- **DTOs com Java Records**: Criar DTOs para requests e responses (ex.: `ServiceRequestDTO`, `ServiceResponseDTO`). NUNCA expor entidades JPA diretamente.
- **Validação com Bean Validation**: Anotar DTOs com `@NotBlank`, `@NotNull`, `@Positive`, etc., e validar no controller com `@Valid`.
- **Global Exception Handler**: Classe `@RestControllerAdvice` tratando `MethodArgumentNotValidException`, `ResourceNotFoundException`, `DataConflictException` e retornando `ProblemDetail`.
- **Paginação e Ordenação**: Endpoints de listagem devem aceitar `Pageable` e retornar `Page<DTO>`.


## 🔍 Destaques dos Slides Originais

Amostra do conteúdo dos slides:

### Slide 1: TÓPICO 15 - TRATAMENTO DE DADOS
```text

```

### Slide 2: Tópico 15 - Tratamento de Dados
```text
Introdução
No Tópico 13 projetamos o contrato da API e no Tópico 14 o estilo REST. Agora
vamos ver, na prática, como implementar essas boas práticas no Spring.
1. DTOs e mapeamento;
2. Validação de entrada;
3. Tratamento de erros e exceções;
4. Paginação, filtros e ordenação.
```

### Slide 3: Tópico 15 - Tratamento de Dados
```text
DTOs e Mapping
Data Transfer Objects (DTOs) são
objetos desenhados exclusivamente
para a transferência de dados entre
camadas ou aplicações.
Eles são a forma pela qual o dado
entra e sai do contrato da API.
```

### Slide 4: Tópico 15 - Tratamento de Dados
```text
O que são DTOs
Usar DTOs em vez de expor as
entidades traz benefícios diretos ao
contrato.
Evitam expor as entidades
diretamente;
Controlam o que é recebido e
```

### Slide 5: Tópico 15 - Tratamento de Dados
```text
DTO x Entidade
Os dois objetos têm papéis diferentes e
não devem ser confundidos.
DTO: objeto do contrato, que define
a forma dos dados na API;
Entidade: objeto de
domínio/persistência, que reflete o
```

### Slide 6: Tópico 15 - Tratamento de Dados
```text
Classes
Um DTO é um padrão de design e pode ser implementado com uma classe
tradicional, mais flexível porém mais verbosa.
public class Pessoa {
private String nome;
private int idade;
// construtor, getters e setters...
```

### Slide 7: Tópico 15 - Tratamento de Dados
```text
Records
Desde o Java 14, é possível declarar um DTO imutável com muito menos código
usando records.
public record Pessoa(String nome, int idade) {}
Records são imutáveis e reduzem o boilerplate. Classes são mais flexíveis quando há
lógica extra.
7 / 43
```

### Slide 8: Tópico 15 - Tratamento de Dados
```text
Acessando Records
Os atributos de um record são privados e acessados por métodos de mesmo nome,
sem prefixo get .
Pessoa pessoa = new Pessoa("Tarsila", 86);
String nome = pessoa.nome();
int idade = pessoa.idade();
8 / 43
```

### Slide 9: Tópico 15 - Tratamento de Dados
```text
Mapeamento de Dados
DTO, Mapper e Entidade
Converter entre DTO e entidade é
papel do Mapper. Sem um
Controller
DTO
Mapper
```

### Slide 10: Tópico 15 - Tratamento de Dados
```text
10 / 43
```

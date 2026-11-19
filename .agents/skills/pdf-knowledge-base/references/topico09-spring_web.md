# Tópico 09 - Spring Web & Estrutura de Projeto

**Categoria:** Fundamentos & Camadas  
**Arquivo Original:** `topico09-spring_web.pdf` (26 slides)  

## 🎯 Visão Geral
Ecossistema Spring, Spring Boot, Spring Initializr, injeção de dependências e controladores REST.

## 📌 Diretrizes e Boas Práticas do Tópico

- Spring Boot simplifica configurações por convenção e traz servidor embutido (Tomcat).
- Estrutura padrão de pacotes: controller, service, repository, model, dto, config, exception.
- Anotações de componentes: @RestController, @Service, @Repository, @Component.
- Endpoints HTTP: @RequestMapping, @GetMapping, @PostMapping, @PutMapping, @DeleteMapping.
- Parâmetros da requisição: @PathVariable (URIs REST), @RequestParam (filtros e paginação), @RequestBody (payloads JSON).
- Injeção de dependência preferencial via construtor com campos 'private final' (garante imutabilidade e testabilidade).

## 💻 Aplicação Prática no Projeto Pião Plus

- Seguir a separação estrita de pacotes: `com.backend.trabalhofinal.controller`, `.service`, `.repository`, `.model`, `.dto`, `.config`, `.exception`.
- Usar injeção de dependência via construtor com Lombok (`@RequiredArgsConstructor`) ou construtor explícito.
- Endpoints REST devem sempre retornar `ResponseEntity<T>` com status HTTP apropriado.


## 🔍 Destaques dos Slides Originais

Amostra do conteúdo dos slides:

### Slide 1: TÓPICO 09 - SPRING WEB
```text

```

### Slide 2: Tópico 09 - Spring Web
```text
O que é Spring?
O spring é um ecossistema de frameworks
para desenvolvimento Java, com foco em
produtividade, organização e baixo
acoplamento.
Pode ser usado para criar aplicações desktop,
web, mobile, microserviços, APIs REST,
```

### Slide 3: Tópico 09 - Spring Web
```text
Spring Framework x Spring
Boot
Spring Framework fornece os modulos e
a base do ecossistema
Spring Boot simplifica a configuracao e
a inicializacao do projeto
Com Spring Boot, o servidor web pode vir
```

### Slide 4: Tópico 09 - Spring Web
```text
Por que usar Spring
Web?
O Spring Web é um módulo do
Spring Framework que facilita a
criação de APIs REST e aplicações
web.
Ele abstrai as complexidades do
```

### Slide 5: Tópico 09 - Spring Web
```text
Spring Initializr
O Spring Initializr e uma
ferramenta online para
gerar projetos Spring Boot.
Para começar um novo
projeto, basta selecionar as
dependencias desejadas e
```

### Slide 6: Tópico 09 - Spring Web
```text
Recomendação de Configuração
As configurações recomendadas para o Spring Initializr nessa disciplina são:
Project : Maven
Language : Java
Spring Boot : versão mais estável e atual
Project Metadata
Group : nome de domínio reverso (ex.: com.exemplo)
```

### Slide 7: Tópico 09 - Spring Web
```text
Dependências
No processo de criação, podemos selecionar
algumas dependências que serão utilizadas no
projeto.
spring-boot-starter-web : para criar APIs
REST
spring-boot-starter-validation : para
```

### Slide 8: Tópico 09 - Spring Web
```text
Outras dependências opcionais incluem:
spring-boot-starter-test : para testes unitários e de integração
lombok : para reduzir boilerplate de código
spring-boot-starter-security : para autenticação e autorização
thymeleaf : para renderização de páginas HTML
flyway ou liquibase : para versionamento de banco de dados
spring-boot-starter-amqp : para integração com RabbitMQ
```

### Slide 9: Tópico 09 - Spring Web
```text
Após a criação do projeto, você
pode fazer o download do
arquivo zip, descompactá-lo e
abrir a pasta no seu editor de
código favorito (como VS Code
ou IntelliJ IDEA).
9 / 26
```

### Slide 10: Tópico 09 - Spring Web
```text
Estrutura basica de projeto
src/main/java/com/exemplo/app/
controller/
service/
repository/
model/
dto/
```

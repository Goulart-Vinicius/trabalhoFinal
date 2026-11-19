# Tópico 14 - Arquitetura REST & Richardson Maturity Model

**Categoria:** Arquitetura REST  
**Arquivo Original:** `topico14-rest.pdf` (40 slides)  

## 🎯 Visão Geral
Os 6 princípios fundamentais do REST (Roy Fielding) e níveis de maturidade de Richardson.

## 📌 Diretrizes e Boas Práticas do Tópico

- Os 6 Princípios REST: Cliente-Servidor, Stateless (sem estado guardado no servidor entre requisições), Cacheable, Interface Uniforme, Sistema em Camadas, Código sob Demanda (opcional).
- Stateless: cada requisição contém toda a informação necessária para ser processada.
- Modelo de Maturidade de Richardson:
-   - Nível 0: The Swamp of POX (um único endpoint, tudo via POST/RPC).
-   - Nível 1: Recursos (endpoints individuais para recursos, ex.: /produtos, /servicos).
-   - Nível 2: Verbos HTTP (uso correto de GET, POST, PUT, DELETE e status codes 200, 201, 404, etc.).
-   - Nível 3: HATEOAS (Hypermedia As The Engine Of Application State - links navegáveis na resposta).

## 💻 Aplicação Prática no Projeto Pião Plus

- Arquitetura estritamente **Stateless** (nenhum estado do cliente mantido em sessão no servidor).
- Alcançar o **Nível 2** do Richardson Maturity Model (URIs de recursos bem definidas + métodos HTTP semânticos + status codes corretos).


## 🔍 Destaques dos Slides Originais

Amostra do conteúdo dos slides:

### Slide 1: TÓPICO 14 - REST
```text

```

### Slide 2: Tópico 14 - REST
```text
Arquiteturas de
Comunicação
A comunicação entre sistemas é um
dos desafios para o desenvolvimento
de aplicações para web.
Mesmo com um protocolo
padronizado como o HTTP, ainda
```

### Slide 3: Tópico 14 - REST
```text
Exemplo de Arquitetura
Imagine que como Arquiteto de Sistemas você precisa integrar 3 sistemas diferentes
com um front-end, cada um com sua própria API e equipe de desenvolvimento.
Sistema A: API Funcionários
Sistema B: API Clientes
Sistema C: API Produtos
Sistema D: Front-end
```

### Slide 4: Tópico 14 - REST
```text
4 / 40
```

### Slide 5: Tópico 14 - REST
```text
5 / 40
```

### Slide 6: Tópico 14 - REST
```text
Modelos
Nesse contexto, temos diferentes modelos de comunicação que se propõe a
padronizar a comunicação usando como base o protocolo HTTP:
REST
SOAP
GraphQL
gRPC
```

### Slide 7: Tópico 14 - REST
```text
REST
REST é um acrônimo para
Representational State Transfer. É
uma arquitetura para sistemas de
hipermidia distribuidas.
Em linhas gerais, a arquitetura REST
compreende um sistema
```

### Slide 8: Tópico 14 - REST
```text
SOAP
SOAP é um protocolo de troca de
mensagens estruturadas usando
XML. Oferece suporte a transações
mais complexas, porém é mais
complexo de implementar e
consumir.
```

### Slide 9: Tópico 14 - REST
```text
GraphQL
Protocolo mais flexível que o REST,
com suporte à streaming de dados e
que permite a criação de queries
mais dinâmicas. Complexo quando
usado para esquemas muito
grandes.
```

### Slide 10: Tópico 14 - REST
```text
gRPC
Protocolo de comunicação entre
aplicações, com suporte a
streaming de dados e que permite
a criação de queries mais dinâmicas.
Mais complexo para tarefas simples.
10 / 40
```

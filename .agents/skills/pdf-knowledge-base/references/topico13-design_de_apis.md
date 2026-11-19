# Tópico 13 - Design de APIs & Contratos

**Categoria:** Arquitetura de API  
**Arquivo Original:** `topico13-design_de_apis.pdf` (34 slides)  

## 🎯 Visão Geral
A API como contrato, design de URIs, negociação de conteúdo, versionamento e Problem Details RFC 9457.

## 📌 Diretrizes e Boas Práticas do Tópico

- Design-first vs Code-first: A API é a interface pública e deve ser estável e padronizada.
- Design de URIs: Usar substantivos no plural (/services, /contractors), letras minúsculas e kebab-case.
- Não usar verbos nas URIs: usar o verbo HTTP para indicar a ação (GET /services e não /getServices).
- Hierarquia de sub-recursos: /services/{id}/tools para recursos dependentes.
- Negociação de conteúdo: Content-Type (formato que envio) e Accept (formato que espero receber).
- Estratégia de versionamento: No caminho da URI (/api/v1/...) ou via headers.
- Padronização de Erros: RFC 7807 / RFC 9457 (Problem Details for HTTP APIs) usando application/problem+json.
- Campos do Problem Details: type (URI explicativa), title (resumo), status (código HTTP), detail (mensagem amigável), instance (URI da requisição).

## 💻 Aplicação Prática no Projeto Pião Plus

- URIs no plural e kebab-case: `/api/v1/services`, `/api/v1/contractors`, `/api/v1/workers`, `/api/v1/tools`.
- Evitar verbos na URI (ex.: usar `POST /services/{id}/accept` ou `PATCH /services/{id}/status`, e nunca `/acceptService`).
- Padronizar respostas de erro conforme **RFC 9457 (Problem Details)** usando `application/problem+json`.
- Documentar contratos via OpenAPI (`springdoc-openapi`).


## 🔍 Destaques dos Slides Originais

Amostra do conteúdo dos slides:

### Slide 1: TÓPICO 13 - DESIGN DE APIS
```text

```

### Slide 2: Tópico 13 - Design de APIs
```text
Visão geral da aula
Nesta aula tratamos a API como um contrato que precisa ser projetado, versionado,
padronizado e documentado.
1. O contrato da API;
2. Representações e negociação de conteúdo;
3. Versionamento;
4. Erros padronizados com Problem Details;
```

### Slide 3: Tópico 13 - Design de APIs
```text
Por que Design de APIs?
Uma API é a porta de entrada do
seu sistema para outros sistemas:
aplicativos mobile, front-ends,
integrações e parceiros.
Diferente de uma tela de aplicação,
uma API é um produto consumido
```

### Slide 4: Tópico 13 - Design de APIs
```text
API como contrato
Uma API estabelece um contrato
entre fornecedor e consumidor.
A API como contrato
1. O que cada recurso expõe;
requisição
Fornecedor (API)
```

### Slide 5: Tópico 13 - Design de APIs
```text
Design-first x Code-first
Há duas formas de conduzir o design
de uma API, e a escolha muda o
momento em que o contrato é
definido.
Design-first x Code-first
Design-first
```

### Slide 6: Tópico 13 - Design de APIs
```text
URI, URL e URN
Um recurso precisa ser identificado de
forma única. Na Web, essa identificação é
feita por um URI, cuja sintaxe é definida pelo
RFC 3986.
Termo Significado
URI
```

### Slide 7: Tópico 13 - Design de APIs
```text
Sintaxe de uma URL
Uma URL combina esquema, host
e caminho, e pode incluir query
string e fragmento.
esquema : protocolo de acesso
(ex.: https );
host : servidor (ex.:
```

### Slide 8: Tópico 13 - Design de APIs
```text
Recursos e hierarquia
Um recurso pode ser identificado de forma hierárquica, expressando relações entre
recursos.
/usuarios
/usuarios/fotos
/time/jogador
/treinador/pokemon/25
```

### Slide 9: Tópico 13 - Design de APIs
```text
Design de URI
A sintaxe de URI é definida pelo RFC 3986. Já o design de URI é uma convenção
amplamente adotada, mas não prescrita por RFC.
O objetivo é tornar as rotas previsíveis e legíveis para quem consome a API.
9 / 34
```

### Slide 10: Tópico 13 - Design de APIs
```text
Gramática dos recursos
Use substantivos para representar recursos e deixe os verbos para os métodos HTTP.
Papel
Descrição
Document Objeto singular
Collection
Store
```

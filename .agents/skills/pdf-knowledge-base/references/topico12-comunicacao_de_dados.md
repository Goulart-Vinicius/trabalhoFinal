# Tópico 12 - Comunicação de Dados & Serialização

**Categoria:** Interoperabilidade  
**Arquivo Original:** `topico12-comunicacao_de_dados.pdf` (31 slides)  

## 🎯 Visão Geral
Formatos estruturados para troca de dados entre plataformas heterogêneas, foco em JSON e Jackson.

## 📌 Diretrizes e Boas Práticas do Tópico

- Serialização: objeto em memória -> formato intercambiável (ex.: JSON/bytes).
- Desserialização: formato intercambiável -> objeto em memória.
- Por que JSON? Leveza, legibilidade humana, compatibilidade universal com a web.
- Tipos primitivos no JSON: string, number, boolean, null, object ({}), array ([]).
- Biblioteca Jackson no Spring: conversão automática de payloads via HttpMessageConverter.

## 💻 Aplicação Prática no Projeto Pião Plus

- Utilizar JSON para todas as comunicações REST.
- Nomenclatura em JSON em camelCase.
- Serialização gerenciada pelo Jackson com suporte a Java 8 Date/Time e Java Records.


## 🔍 Destaques dos Slides Originais

Amostra do conteúdo dos slides:

### Slide 1: TÓPICO 12 - COMUNICAÇÃO DE DADOS
```text

```

### Slide 2: Tópico 12 - Comunicação de Dados
```text
Por que formatos de troca de
dados?
Objetos na memória são incompatíveis entre
aplicações e linguagens;
É preciso um formato que possa ser
reconhecido por diferentes plataformas;
O processo de conversão deve ter custo
```

### Slide 3: Tópico 12 - Comunicação de Dados
```text
Serialização e Desserialização
Serialização: converte um objeto em memória para um formato armazenável ou
transferível;
Desserialização: reconstrói um objeto a partir de um dado serializado;
O formato escolhido define como os tipos são representados.
3 / 31
```

### Slide 4: Tópico 12 - Comunicação de Dados
```text
Serialização: objeto em memória → JSON
Objeto Java (POJO)
JSON (texto)
class Produto {
{
Long id = 10L;
"id": 10,
```

### Slide 5: Tópico 12 - Comunicação de Dados
```text
Formatos Estruturados
Existem diversos formatos para troca de dados, independentes de linguagem e
plataforma:
JSON — leve e dominante em APIs modernas;
XML — flexível, comum em sistemas corporativos/SOAP;
YAML — muito usado em configurações;
CSV — dados tabulares separados por vírgula;
```

### Slide 6: Tópico 12 - Comunicação de Dados
```text
Comparação entre formatos
Formato
Tipo
Verbosidade
JSON
Texto
Baixa
```

### Slide 7: Tópico 12 - Comunicação de Dados
```text
JSON
JSON (JavaScript Object Notation) é um formato
de troca de dados em modo texto, derivado da
notação de objetos do JavaScript.
É amplamente usado em APIs Web por ser
simples, leve e de fácil parsing.
7 / 31
```

### Slide 8: Tópico 12 - Comunicação de Dados
```text
Características do JSON
Formato para troca de dados;
Independente de linguagem de programação;
Sintaxe simples e textual;
Fácil de ler por humanos e por máquinas.
8 / 31
```

### Slide 9: Tópico 12 - Comunicação de Dados
```text
Exemplo JSON
{
"usuarios": {
"john": {
"email": "john@matrix.com",
"senha": "12345"
},
```

### Slide 10: Tópico 12 - Comunicação de Dados
```text
Sintaxe JSON
O formato JSON segue as seguintes regras:
Os dados são encapsulados em pares ( chave: valor );
Os pares são separados por , (vírgula);
Um objeto é encapsulado por { } (chaves);
Vetores são encapsulados por [ ] (colchetes);
As chaves são sempre circundadas por " " (aspas duplas).
```

# Tópico 11 - Protocolo HTTP & Semântica REST

**Categoria:** Protocolo de Rede  
**Arquivo Original:** `topico11-protocolo_http.pdf` (43 slides)  

## 🎯 Visão Geral
Pilhas de rede, estrutura de requisição/resposta HTTP, semântica de métodos e códigos de status.

## 📌 Diretrizes e Boas Práticas do Tópico

- Estrutura da requisição HTTP: Linha de comando (Método + URI + Versão), Cabeçalhos e Corpo.
- Estrutura da resposta HTTP: Linha de status (Versão + Código + Mensagem), Cabeçalhos e Corpo.
- Métodos Seguros (Safe): GET, HEAD, OPTIONS (não alteram estado do servidor).
- Métodos Idempotentes: GET, HEAD, PUT, DELETE, OPTIONS (múltiplas chamadas idênticas produzem o mesmo efeito final).
- Métodos Não-Idempotentes: POST (criação de recursos), PATCH (modificação parcial de recursos).
- Códigos de Status Essenciais: 200 OK, 201 Created (deve conter cabeçalho Location), 204 No Content, 400 Bad Request, 401 Unauthorized (sem autenticação), 403 Forbidden (sem permissão), 404 Not Found, 409 Conflict, 422 Unprocessable Entity, 500 Internal Error.
- Diferença crucial: 401 = 'Quem é você?' (falha de autenticação); 403 = 'Você não pode fazer isso' (falha de autorização).

## 💻 Aplicação Prática no Projeto Pião Plus

- `POST /api/v1/services` retorna `201 Created` com header `Location`.
- `DELETE /api/v1/...` retorna `204 No Content`.
- Erros de validação retornam `400 Bad Request` ou `422 Unprocessable Entity`.
- Falta de token JWT retorna `401 Unauthorized`; papel inválido retorna `403 Forbidden`.


## 🔍 Destaques dos Slides Originais

Amostra do conteúdo dos slides:

### Slide 1: TÓPICO 11 - PROTOCOLO HTTP
```text

```

### Slide 2: Tópico 11 - Protocolo HTTP
```text
Protocolos
TCP e IP , responsáveis pelo endereçamento e transmissão de pacotes;
DNS , responsável pela tradução de endereços para nomes de domínio;
HTTP e HTTPS , responsáveis pelo tráfego de mensagens entre aplicações;
2 / 43
```

### Slide 3: Tópico 11 - Protocolo HTTP
```text
3 / 43
```

### Slide 4: Tópico 11 - Protocolo HTTP
```text
4 / 43
```

### Slide 5: Tópico 11 - Protocolo HTTP
```text
TCP e IP
Os protocolos TCP e IP são geralmente utilizados como base para todas as trocas de
dados em web services
TCP: Garante integridade, ordem e entrega final dos pacotes
IP: roteamento dos pacotes através do endereço IP
5 / 43
```

### Slide 6: Tópico 11 - Protocolo HTTP
```text
DNS
Domain Name System,
responsável pela tradução
dos nomes de domínio
(ex.: exemplo.com.br) para
um endereço IP (ex.:
20.30.2.1)
```

### Slide 7: Tópico 11 - Protocolo HTTP
```text
Cliente e Servidor
O cliente inicia a comunicação (navegador, app mobile, Postman, curl );
O servidor processa a requisição e devolve uma resposta;
A conversa segue o modelo requisição/resposta;
Antes da mensagem HTTP há uma conexão de transporte (TCP) e, em HTTPS,
um handshake TLS.
7 / 43
```

### Slide 8: Tópico 11 - Protocolo HTTP
```text
Rede (Internet)
Cliente
Requisição HTTP
Servidor
Navegador / App
Postman / curl
GET /produtos · Authorization: Bearer ...
```

### Slide 9: Tópico 11 - Protocolo HTTP
```text
Estabelecendo uma
conexão
Sempre que uma requisição HTTP é
feita, é preciso que as camadas de
rede/transporte realizem a conexão
com o servidor antes de realizar
qualquer requisição.
```

### Slide 10: Tópico 11 - Protocolo HTTP
```text
Protocolo HTTP
Camada de Aplicação
Requisição/Resposta
Protocolo sem estado (stateless)
Porta 80
10 / 43
```

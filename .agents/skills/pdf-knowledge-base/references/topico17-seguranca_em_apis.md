# Tópico 17 - Segurança em APIs com Spring Security & JWT

**Categoria:** Segurança  
**Arquivo Original:** `topico17-seguranca_em_apis.pdf` (86 slides)  

## 🎯 Visão Geral
Autenticação vs Autorização, tokens JWT stateless, configuração do Spring Security e mitigação do OWASP Top 10 API.

## 📌 Diretrizes e Boas Práticas do Tópico

- Defesa em Profundidade: Camadas de segurança desde a borda até o dado.
- Identificação (quem diz ser) -> Autenticação (prova com credenciais) -> Autorização (permissão para executar a ação).
- Diferença entre 401 (não autenticado) e 403 (autenticado, mas proibido para aquela Role).
- Autenticação Stateless com JWT: Header (alg), Payload (claims), Signature (HMAC-SHA256). O servidor não guarda sessão na memória.
- Spring Security 7.x: SecurityFilterChain configurado como STATELESS, desabilitando CSRF (pois não usamos cookies/sessão de navegador) e configurando CORS explicitamente.
- Filtro JWT (OncePerRequestFilter): intercepta a requisição, valida o token do cabeçalho 'Authorization: Bearer <token>' e autentica no SecurityContextHolder.
- Armazenamento seguro de senhas: Uso obrigatório de BCryptPasswordEncoder.
- OWASP API Top 10: Prevenção contra BOLA (Broken Object Level Authorization), Broken Authentication, Mass Assignment e BFLA.

## 💻 Aplicação Prática no Projeto Pião Plus

- **Spring Security 7.x**: `SecurityFilterChain` stateless com proteção CSRF desabilitada (adequado para APIs REST baseadas em token).
- **JWT com JJWT 0.12.6**: Autenticação com cabeçalho `Authorization: Bearer <token>`.
- **RBAC**: Permissões baseadas em papéis (`ROLE_CONTRACTOR`, `ROLE_WORKER`, `ROLE_ADMIN`) utilizando `@PreAuthorize`.
- **Criptografia de Senhas**: `BCryptPasswordEncoder` para hash seguro das senhas dos usuários.
- **OWASP API Security**: Validação rigorosa de BOLA (impedir que um contratante altere serviço de outro).


## 🔍 Destaques dos Slides Originais

Amostra do conteúdo dos slides:

### Slide 1: TÓPICO 17 - SEGURANÇA EM APIS
```text

```

### Slide 2: Tópico 17 - Segurança em APIs
```text
Controle de Acesso
Uma API exposta sem controle
permite que qualquer cliente leia,
altere ou apague dados. Antes de
escolher a tecnologia, precisamos
enxergar onde a segurança falha.
2 / 86
```

### Slide 3: Tópico 17 - Segurança em APIs
```text
API aberta: qualquer cliente acessa
SPA
Mobile
API
sem autenticação
sem autorização
Integração
```

### Slide 4: Tópico 17 - Segurança em APIs
```text
Nossa API de produtos está aberta
# Qualquer pessoa consegue ler
curl http://localhost:8080/produtos
# Qualquer pessoa consegue criar
curl -X POST http://localhost:8080/produtos \
-H "Content-Type: application/json" \
-d '{"nome":"Invasor","preco":1.0,"categoria":"Teste"}'
```

### Slide 5: Tópico 17 - Segurança em APIs
```text
Defesa em profundidade
Segurança não é uma biblioteca que se adiciona no final.
Menor privilégio: cada um acessa só o necessário.
Falha segura: em dúvida, negue.
Não confie no cliente: valide tudo no servidor.
Camadas: HTTPS, autenticação, autorização,
validação, logs.
```

### Slide 6: Tópico 17 - Segurança em APIs
```text
Identificação, autenticação e
autorização
O processo completo de controle de acesso
envolve etapas de identificação, autenticação e
autorização.
6 / 86
```

### Slide 7: Tópico 17 - Segurança em APIs
```text
Identificação
Identificação é dizer quem você é.
username ou e-mail no login;
client_id de uma integração;
sub de um token;
um ID enviado na URL.
Identificar não prova nada. Qualquer cliente
```

### Slide 8: Tópico 17 - Segurança em APIs
```text
Autenticação
Autenticação é provar a identidade declarada.
algo que você sabe: senha, PIN;
algo que você tem: celular, token,
certificado;
algo que você é: biometria.
Se a prova falha, a resposta correta é 401
```

### Slide 9: Tópico 17 - Segurança em APIs
```text
Autorização
Autorização é decidir o que a identidade
autenticada pode fazer.
roles ( USER , ADMIN );
authorities ( produtos:read ,
produtos:write );
scopes OAuth2 ( produtos.read );
```

### Slide 10: Tópico 17 - Segurança em APIs
```text
Da identificação à autorização
1. Identificação
2. Autenticação
3. Autorização
Quem o cliente diz ser
Prova a identidade
O que pode fazer
```

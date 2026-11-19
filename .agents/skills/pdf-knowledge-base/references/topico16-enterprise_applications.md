# Tópico 16 - Enterprise Applications & Arquitetura em Camadas

**Categoria:** Arquitetura Corporativa  
**Arquivo Original:** `topico16-enterprise_applications.pdf` (33 slides)  

## 🎯 Visão Geral
Padrões corporativos (Martin Fowler), isolamento de camadas, transações ACID e concorrência.

## 📌 Diretrizes e Boas Práticas do Tópico

- Conceito de Enterprise Applications: Aplicações que lidam com grandes volumes de dados complexos, concorrência e regras de negócio críticas.
- Arquitetura em Camadas (Layered Architecture): Controller (HTTP/Entrada) -> Service (Regras de negócio/Transações) -> Repository (Acesso a dados).
- Transações: Uso de @Transactional nos métodos de serviço para garantir atomicidade, consistência, isolamento e durabilidade (ACID).
- Concorrência: Controle de concorrência com Optimistic Locking (@Version na entidade) para evitar perdas de atualização (lost updates) em ambientes multiusuário.

## 💻 Aplicação Prática no Projeto Pião Plus

- Camada de serviço (`@Service`) encapsula 100% da regra de negócio e orquestração de transações.
- Métodos que modificam dados devem ser anotados com `@Transactional`.
- Controle de concorrência com `@Version` (Optimistic Locking) no aceite de serviços por trabalhadores rurais para evitar que dois trabalhadores aceitem a mesma vaga simultaneamente.


## 🔍 Destaques dos Slides Originais

Amostra do conteúdo dos slides:

### Slide 1: TÓPICO 16 - ENTERPRISE APPLICATIONS
```text

```

### Slide 2: Tópico 16 - Enterprise Applications
```text
Enterprise Applications
"Os aplicativos corporativos tratam da exibição, manipulação e armazenamento
de grandes quantidades de dados muitas vezes complexos e do suporte ou
automação de processos de negócios com esses dados." - Martin Fowler
Multi-usuário e concorrência
Alto padrão (Patterns e Arquitetura)
Persistência, Validação, Integridade, Transações, Camadas...
```

### Slide 3: Tópico 16 - Enterprise Applications
```text
3 / 33
```

### Slide 4: Tópico 16 - Enterprise Applications
```text
RESTful Services
Interface padronizada para troca de dados
Baseado em Recursos
Sistema de Camadas
REST Design é aplicado nos controladores
4 / 33
```

### Slide 5: Tópico 16 - Enterprise Applications
```text
Camadas de uma Aplicação
Organizar a aplicação em camadas significa separar responsabilidades: cada camada
tem um papel bem definido e se comunica apenas com as camadas vizinhas.
Isso reduz o acoplamento e torna o código mais fácil de entender, testar e evoluir.
5 / 33
```

### Slide 6: Tópico 16 - Enterprise Applications
```text
Arquitetura em
camadas
6 / 33
```

### Slide 7: Tópico 16 - Enterprise Applications
```text
Alguns recursos são
implementados em
intercamadas
7 / 33
```

### Slide 8: Tópico 16 - Enterprise Applications
```text
Responsabilidades das Camadas
Camada
External
Service
Domínio
Responsabilidade
Expor a API e traduzir HTTP
```

### Slide 9: Tópico 16 - Enterprise Applications
```text
Desenvolvimento
External Layer
- Validações
- HTTP Codes
- Controller REST
9 / 33
```

### Slide 10: Tópico 16 - Enterprise Applications
```text
Validações
Validações para entidades e records
garantindo integridade dos dados.
Bean Validation fornece uma
forma comum de validação por
meio de declaração de restrição
e metadados para aplicativos
```

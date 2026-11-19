# Tópico 16 - Escalabilidade & Performance em APIs

**Categoria:** Engenharia de Performance  
**Arquivo Original:** `topico16-escalabilidade_performance.pdf` (59 slides)  

## 🎯 Visão Geral
Diferença entre performance e escalabilidade, profiling, aplicações stateless, cache e consultas JPA eficientes.

## 📌 Diretrizes e Boas Práticas do Tópico

- Performance (rapidez/latência de uma requisição) vs Escalabilidade (capacidade de lidar com mais carga aumentando instâncias).
- Métricas chave: Latência (p50, p95, p99), Throughput (requisições por segundo) e Consumo de Recursos.
- Aplicações Stateless são a chave para escalabilidade horizontal: qualquer instância pode atender qualquer requisição atrás de um Load Balancer.
- Otimização no JPA/Hibernate: Evitar o problema de N+1 consultas usando JOIN FETCH no JPQL ou @EntityGraph.
- Cache: Cabeçalhos HTTP (Cache-Control, ETag) e cache em memória/Redis (@Cacheable).
- Indexação no banco de dados para chaves estrangeiras e colunas usadas em filtros/ordenação.

## 💻 Aplicação Prática no Projeto Pião Plus

- Aplicação preparada para escalar horizontalmente sem persistência de sessão.
- **Evitar N+1 Queries**: Utilizar `@EntityGraph` ou `JOIN FETCH` nas consultas de `Service` que carregam `Tool` e `Contractor`.
- Utilizar paginação em todos os endpoints de busca para evitar sobrecarga de memória (OWASP API4).


## 🔍 Destaques dos Slides Originais

Amostra do conteúdo dos slides:

### Slide 1: TÓPICO 16 - ESCALABILIDADE E PERFORMANCE
```text

```

### Slide 2: Tópico 16 - Escalabilidade e Performance
```text
Objetivos da aula
Ao final, você deve conseguir:
Diferenciar performance de escalabilidade;
Reconhecer gargalos e medir antes de otimizar;
Projetar aplicações stateless com múltiplas instâncias;
Usar cache HTTP e Redis com estratégias de invalidação;
Identificar gargalos de banco e escrever consultas eficientes;
```

### Slide 3: Tópico 16 - Escalabilidade e Performance
```text
O que é
escalabilidade?
Visão geral: escalando a API de produtos
À medida que a carga de
API 1
stateless
sessão/cache
```

### Slide 4: Tópico 16 - Escalabilidade e Performance
```text
Performance x
escalabilidade
Performance é fazer a
mesma carga com menos
tempo e recurso.
Performance x escalabilidade
Performance
```

### Slide 5: Tópico 16 - Escalabilidade e Performance
```text
Latência, throughput e recursos
Conceito
Pergunta que responde
Latência
Quanto tempo uma requisição demora?
Throughput
Quantas requisições por segundo o sistema atende?
```

### Slide 6: Tópico 16 - Escalabilidade e Performance
```text
Percentil
O percentil indica o tempo abaixo do qual uma porcentagem das requisições se
encontra.
p95 = 300 ms → 95% das
requisições terminam em até 300
ms
6 / 59
```

### Slide 7: Tópico 16 - Escalabilidade e Performance
```text
Métricas e níveis de serviço
Para medir e comunicar qualidade do serviço, usamos indicadores, objetivos e
acordos:
Sigla
O que é
Exemplo
SLI
```

### Slide 8: Tópico 16 - Escalabilidade e Performance
```text
Como encontrar o gargalo
Como encontrar o gargalo
1. Medir
2. Analisar
latência, RPS, erros
logs, traces, profiling
CPU, memória, I/O
```

### Slide 9: Tópico 16 - Escalabilidade e Performance
```text
Na prática: teste de carga
Teste de carga responde: quantas requisições o sistema aguenta antes de degradar?
Use cenários realistas e observe p95/p99, não apenas a média.
hey -z 30s -c 50 http://localhost:8080/produtos
Um teste de carga simples com hey envia requisições por 30 segundos, com 50
concorrentes.
Alternativas: k6, JMeter e Gatling.
```

### Slide 10: Tópico 16 - Escalabilidade e Performance
```text
10 / 59
```

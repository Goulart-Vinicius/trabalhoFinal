# Tópico 10 - Persistência de Dados & Spring Data JPA

**Categoria:** Persistência  
**Arquivo Original:** `topico10-persistencia_de_dados.pdf` (23 slides)  

## 🎯 Visão Geral
Mapeamento objeto-relacional (ORM), ciclo de vida de entidades JPA e repositórios Spring Data.

## 📌 Diretrizes e Boas Práticas do Tópico

- Diferença entre dados persistentes (banco de dados) e dados efêmeros (memória/sessão).
- Entidades JPA anotadas com @Entity, @Table, chave primária com @Id e @GeneratedValue.
- Uso de JpaRepository<Entidade, TipoId> para operações padrão de CRUD e paginação sem código boilerplate.
- Métodos derivados de consulta (derived query methods): findByNome, findByStatus, etc.
- Camada de Serviço intermediando regras de negócio e chamadas ao repositório.

## 💻 Aplicação Prática no Projeto Pião Plus

- Entidades de banco (`Tool`, `Contractor`, `Worker`, `Service`) mapeadas com JPA e Hibernate.
- Repositórios estendem `JpaRepository<T, UUID>`.
- Métodos do repositório devem ser consultados antes de criar queries manuais.


## 🔍 Destaques dos Slides Originais

Amostra do conteúdo dos slides:

### Slide 1: TÓPICO 10 - PERSISTÊNCIA DE DADOS
```text

```

### Slide 2: Tópico 10 - Persistência de Dados
```text
Persistência de Dados
Dado preservados após o tempo
de vida da aplicação;
Oposto de Dados Efêmeros;
Dados armazenados diferentes
estruturas de hardware/software;
Não confundir com Estruturas
```

### Slide 3: Tópico 10 - Persistência de Dados
```text
Exemplos de dados persistentes
Clipe de música salvo no sistema de arquivos;
O sistema de arquivos pode estar contido em um HDD ou Pendrive.
Registro de compra, salvo em um banco de dados Postgres
O banco de dados é uma abstração para os dados que serão armazenados
em uma mídia persistente (como um HDD);
Logs de erros da aplicação armazenados em um arquivo de texto;
```

### Slide 4: Tópico 10 - Persistência de Dados
```text
Não são exemplos de dados persistentes
Objetos da aplicação mantidos na memória;
Mensagens HTTP ou de qualquer outro protocolo de rede;
Qualquer tipo de dado armazenado em memória não persistente (DRAM, Cache,
Registradores).
4 / 23
```

### Slide 5: Tópico 10 - Persistência de Dados
```text
Camada de Persistência
Vamos definir uma nova camada de
persistência para abstrair todas as
interações relacionadas à
persistência dos dados.
Para isso vamos usar um padrão
(pattern) chamado Repositórios.
```

### Slide 6: Tópico 10 - Persistência de Dados
```text
Repositórios
Isolamento da persistência dos dados;
Mediação entre domínio (models) e
mapeamento (relacional);
Define operações da aplicação sobre a
persistência.
Repository Pattern por Martin Fowler
```

### Slide 7: Tópico 10 - Persistência de Dados
```text
Repositórios no Spring
Utiliza o Spring Data JPA como
base;
Define uma mesma interface
para todos os tipos de
persistência;
Recebe um driver e, em
```

### Slide 8: Tópico 10 - Persistência de Dados
```text
Dependências
Spring Web
Spring Data JPA
Conexão com Banco (H2,
Postgres, Maria, Oracle...)
8 / 23
```

### Slide 9: Tópico 10 - Persistência de Dados
```text
Classes de Repositório
Das classes abaixo, pela hierarquia de funcionalidades e herança:
Repository
CrudRepository
PagingAndSortingRepository
JPARepository
Repository possui a menor quantidade de métodos, enquanto JPARepository
```

### Slide 10: Tópico 10 - Persistência de Dados
```text
Model
No modelo, vamos adicionar as anotações @Entity e @Table (com o nome da
tabela a ser gerada), além de um @Id @GeneratedValue , que define a chave primária
e automatiza a geração do ID.
@Entity
@Table(name = "produtos")
public class Produto {
```

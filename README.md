# Brasileirão CLI

Projeto individual de Java que simula um campeonato brasileiro pelo terminal. Os times ficam salvos em um banco MySQL e as rodadas são sorteadas na hora.

## Tecnologias

- Java 21
- Maven
- MySQL 8
- JDBC (`mysql-connector-j`)

## Como executar

```bash
mvn compile exec:java
```

## Banco de dados

O script de criação fica em [`banco/script.sql`](banco/script.sql).

```bash
mysql -u root -p < banco/script.sql
```

O script cria o banco `brasileirao` e a tabela `time`.

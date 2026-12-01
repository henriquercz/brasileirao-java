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

## Funcionalidades

- Cadastro de times tradicionais e emergentes
- Listagem de todos os times salvos no banco
- Busca por nome ou sigla
- Simulação de rodada com resultados aleatórios
- Classificação com pontos, saldo de gols e posição

## Menu

```text
1 - Cadastrar time
2 - Listar times
3 - Buscar time
4 - Simular rodada
5 - Ver classificação
0 - Sair
```

No cadastro, escolha entre time tradicional (tem quantidade de títulos) e emergente (tem anos na Série A). A força final é a força base mais um bônus: até 5 pontos pelos títulos ou até 3 pontos pelos anos na Série A.

## Diagrama de classes

![Diagrama de classes](docs/diagrama.png)

Fonte do diagrama: [docs/diagrama.puml](docs/diagrama.puml)

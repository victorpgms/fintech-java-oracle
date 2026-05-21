# FintechCode

Projeto acadêmico desenvolvido para a FIAP, com foco na construção de uma aplicação Java para controle de movimentações financeiras utilizando banco de dados Oracle.

## Sobre o projeto

O projeto simula parte da estrutura de uma aplicação Fintech, permitindo o cadastro e a consulta de movimentações financeiras, separadas por tipos como:

- Receitas
- Despesas
- Investimentos
- Movimentações gerais

A aplicação foi desenvolvida em Java, utilizando JDBC para conexão com banco de dados Oracle e organização em camadas, separando models, DAOs, factory de conexão e classes de teste.

## Tecnologias utilizadas

- Java
- Maven
- JDBC
- Oracle Database
- SQL
- IntelliJ IDEA

## Estrutura do projeto

```text
src/
└── main/
    └── java/
        └── br/com/fiap/fintech/
            ├── dao/
            │   ├── DespesaDao.java
            │   ├── InvestimentoDao.java
            │   ├── MovimentacaoDao.java
            │   └── ReceitaDao.java
            │
            ├── factory/
            │   └── ConnectionFactory.java
            │
            ├── model/
            │   ├── Despesa.java
            │   ├── Investimento.java
            │   ├── Movimentacao.java
            │   └── Receita.java
            │
            └── view/
                ├── TesteConexao.java
                ├── TesteDespesa.java
                ├── TesteInvestimento.java
                ├── TesteMovimentacao.java
                └── TesteReceita.java
```

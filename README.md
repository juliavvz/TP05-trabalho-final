# Cadastro de Aluno de Academia

Trabalho prático de LPII (Java) — IFSP Campus Cubatão.

Aplicação desktop em Java Swing para cadastrar alunos de academia em um banco SQLite e apresentar os dados preenchidos em formato JSON.

## Requisitos

- Java 17 ou superior
- Maven 3.8 ou superior

## Como executar

Na raiz do projeto, execute:

```bash
mvn clean compile
mvn exec:java
```

O arquivo `academia.db` é criado automaticamente na raiz do projeto na primeira execução.

## Funcionalidades

- **Incluir:** salva nome, idade, peso, altura e objetivo no banco SQLite.
- **Limpar:** limpa todos os campos do formulário.
- **Apresenta Dados:** converte os dados digitados em JSON e mostra em um `JOptionPane`.
- **Sair:** encerra a aplicação.

A tabela é criada automaticamente com os campos `nome`, `idade`, `peso`, `altura` e `objetivo`.

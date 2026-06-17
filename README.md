# AuthFlow

Sistema de autenticação e gerenciamento de usuários desenvolvido em Java com JDBC e MySQL.

## Sobre o Projeto

O AuthFlow é uma aplicação de console que permite o gerenciamento de usuários com diferentes níveis de acesso.

O projeto foi desenvolvido com foco em praticar:

* Programação Orientada a Objetos (POO)
* Java
* JDBC
* MySQL
* Estruturação de projetos
* Manipulação de banco de dados
* Controle de acesso por perfil

## Funcionalidades

### Usuário

* Login
* Visualizar perfil
* Alterar nome
* Alterar senha
* Excluir a própria conta

### Administrador

* Cadastrar usuários
* Cadastrar administradores
* Listar usuários
* Atualizar usuários
* Remover usuários
* Visualizar estatísticas do sistema

## Tecnologias Utilizadas

* Java
* MySQL
* JDBC (MySQL Connector/J)
* Visual Studio Code

## Estrutura do Projeto

```text
admin/
app/
database/
model/
sistema/
user/
```

## Banco de Dados

O projeto utiliza MySQL para armazenamento dos dados.

O arquivo `schema.sql` cria automaticamente:

* Banco de dados `authflow`
* Tabela `usuarios`
* Usuários de demonstração

## Instalação

### 1. Clone o repositório

```bash
git clone URL_DO_REPOSITORIO
```

### 2. Execute o script SQL

```bash
mysql -u root -p < schema.sql
```

### 3. Configure as credenciais do banco

No arquivo `database/Conexao.java`:

```java
private static final String URL =
        "jdbc:mysql://localhost:3306/authflow";

private static final String USUARIO =
        "SEU_USUARIO";

private static final String SENHA =
        "SUA_SENHA";
```

### 4. Execute a aplicação

Execute a classe `Main.java`.

## Usuários para Teste

Administrador:

```text
Usuário: admin
Senha: 12345
```

Usuário comum:

```text
Usuário: user
Senha: 12345
```

## Aprendizados

Durante o desenvolvimento deste projeto foram praticados conceitos importantes como:

* Conexão Java com MySQL
* Operações CRUD
* SQL
* Organização em camadas
* Tratamento de exceções
* Controle de permissões por perfil
* Persistência de dados

## Autor

Desenvolvido por Verissimo como projeto de estudo e portfólio.

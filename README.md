# ToDoList API

API REST desenvolvida com **Java e Spring Boot** para gerenciamento de tarefas. O projeto permite criar, consultar, atualizar e excluir tarefas, utilizando PostgreSQL para persistência dos dados.

O objetivo é aplicar conceitos fundamentais de desenvolvimento Back-end, organização em camadas, persistência de dados, validação e tratamento de exceções.

## 🚀 Tecnologias utilizadas

- **Java** – Linguagem de programação.
- **Spring Boot** – Desenvolvimento da API REST.
- **Spring Data JPA** – Abstração da camada de persistência.
- **Hibernate** – Mapeamento objeto-relacional (ORM).
- **PostgreSQL** – Banco de dados relacional.
- **Maven** – Gerenciamento de dependências.
- **Lombok** – Redução de código repetitivo.
- **Bean Validation** – Validação dos dados recebidos pela API.
- **Springdoc OpenAPI / Swagger UI** — documentação e testes dos endpoints REST.

## 📁 Arquitetura do projeto

O projeto utiliza uma arquitetura em camadas, separando as responsabilidades de cada componente.

```text
src/main/java/com/br/DiegoMelo/ToDoList
│
├── Controller
│   └── TodoController.java
│
├── Database
│   ├── Entity
│   │   └── ToDoListEntity.java
│   │
│   └── Repository
│       └── TodoRepository.java
│
├── Dto
│   ├── TodoDtoRequest.java
│   └── TodoDtoResponse.java
│
├── Enums
│   └── StatusTarefa.java
│
├── Exception
│   ├── BadRequestException.java
│   ├── NotFoundException.java
│   ├── InternalErrorException.java
│   └── NotReadableException.java
│
├── Handler
│   └── GlobalExceptionHandler.java
│
└── Service
    └── TodoService.java
```

## ⚙️ Funcionalidades

A API disponibiliza operações CRUD para gerenciamento de tarefas:

| Método HTTP | Endpoint | Descrição |
|---|---|---|
| POST | `/v1/todo` | Criar uma tarefa |
| GET | `/v1/todo` | Listar todas as tarefas |
| GET | `/v1/todo/{id}` | Buscar tarefa por ID |
| PUT | `/v1/todo/{id}` | Atualizar uma tarefa |
| DELETE | `/v1/todo/{id}` | Excluir uma tarefa |

## 📋 Modelo de dados

Cada tarefa possui os seguintes atributos:

| Campo | Tipo | Descrição |
|---|---|---|
| id | Long | Identificador gerado pelo banco de dados |
| nome | String | Nome da tarefa |
| dataCriacao | LocalDate | Data de criação da tarefa |
| status | Enum | Situação atual da tarefa |
| descricao | String | Descrição da tarefa |

### Status disponíveis

- `CONCLUIDA`
- `NAO_CONCLUIDA`
- `EM_ANDAMENTO`
- `FINALIZADA`

## 📩 Exemplo de requisição

### Criar tarefa

**POST** `/v1/todo`

```json
{
    "nome": "Estudar Spring Boot",
    "dataCriacao": "2026-12-07",
    "status": "EM_ANDAMENTO",
    "descricao": "Estudar validações e tratamento de exceções"
}
```

### Exemplo de resposta

```json
{
    "id": 1,
    "nome": "Estudar Spring Boot",
    "dataCriacao": "2026-12-07",
    "status": "EM_ANDAMENTO",
    "descricao": "Estudar validações e tratamento de exceções"
}
```

## 🛡️ Validações e tratamento de exceções

O projeto utiliza Bean Validation para validar os dados recebidos nas requisições.

- `@NotBlank`: impede que o nome seja nulo ou vazio.
- `@NotNull`: impede que a data de criação seja nula.
- `@Valid`: ativa as validações dos objetos recebidos pelo Controller.

Também foram implementadas exceções personalizadas e um `@RestControllerAdvice` para centralizar o tratamento de erros da aplicação.

Principais códigos HTTP utilizados:

| Código | Descrição |
|---|---|
| 200 | Requisição executada com sucesso |
| 201 | Recurso criado |
| 204 | Recurso excluído |
| 400 | Requisição inválida |
| 404 | Recurso não encontrado |
| 500 | Erro interno do servidor |

## 🔧 Configuração e execução

### Pré-requisitos

- Java JDK
- Maven
- PostgreSQL

### 1. Clone o repositório

```bash
git clone URL_DO_SEU_REPOSITORIO
```

### 2. Configure o banco de dados

Crie um banco de dados PostgreSQL chamado `todo`.

Configure as variáveis de ambiente utilizadas pela aplicação:

```properties
DB_USERNAME=seu_usuario
DB_PASSWORD=sua_senha
```

### 3. Configure o application.yml

Exemplo de configuração:

```yaml
spring:
  application:
    name: ToDoList

  datasource:
    url: jdbc:postgresql://localhost:5432/todo
    username: ${DB_USERNAME}
    password: ${DB_PASSWORD}

  jpa:
    hibernate:
      ddl-auto: update
    show-sql: true
```

### 4. Execute a aplicação

Utilizando o Maven:

```bash
mvn spring-boot:run
```

A API estará disponível em:

```text
http://localhost:8080/v1/todo
```
### 📖 Documentação da API

O projeto conta com Swagger/OpenAPI para facilitar a visualização e a exploração dos endpoints.

Com a aplicação em execução, acesse:

http://localhost:8080/swagger-ui/index.html

Por meio do Swagger é possível visualizar os endpoints disponíveis, consultar os parâmetros e testar as operações HTTP diretamente pela interface.

## 🎯 Objetivo do projeto

Este projeto foi desenvolvido com finalidade educacional, como parte da minha evolução nos estudos de desenvolvimento Back-end com Java e Spring Boot.

Durante o desenvolvimento, foram praticados conceitos como:

- Desenvolvimento de APIs REST.
- Arquitetura em camadas (Controller, Service e Repository).
- Injeção de dependência.
- DTOs para transferência de dados.
- ORM com JPA e Hibernate.
- Persistência com Spring Data JPA.
- Validação de dados com Bean Validation.
- Tratamento global de exceções.
- Integração com PostgreSQL.

---

**Desenvolvido por Diego Melo**


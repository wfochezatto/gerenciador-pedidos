# Gerenciador de Pedidos

Projeto desenvolvido como desafio de curso para praticar a criação de uma API REST com Spring Boot. A aplicação permite criar, consultar, atualizar o status e excluir pedidos, persistindo os dados em um banco H2 em memória.

## Tecnologias

- Java 21
- Spring Boot 4.2.1
- Spring Web MVC
- Spring Data JPA
- Bean Validation
- H2 Database
- Springdoc OpenAPI / Swagger UI
- Maven

## Funcionalidades

- Criar pedido informando o cliente
- Validar que o nome do cliente não esteja vazio
- Listar pedidos
- Consultar pedido por ID
- Atualizar o status do pedido
- Excluir pedido

Os pedidos são criados inicialmente com o status `EM_ANDAMENTO`.

## Arquitetura

A aplicação está organizada em camadas:

- **Controller (`controller`)**: recebe as requisições HTTP e delega o processamento ao service.
- **Service (`service`)**: contém as regras de negócio, como definir o status inicial e tratar pedidos inexistentes.
- **Repository (`repository`)**: acessa o banco por meio do Spring Data JPA.
- **Model (`model`)**: representa as entidades e os status do domínio.
- **DTOs (`dtos`)**: definem os dados recebidos e devolvidos pela API.

A injeção de dependência é feita pelo construtor. Essa separação ajuda a manter cada camada responsável por uma parte do sistema.

## Estrutura principal

```text
src/
├── main/
│   ├── java/com/pedidos/
│   │   ├── controller/
│   │   ├── dtos/
│   │   ├── model/
│   │   ├── repository/
│   │   ├── service/
│   │   └── DemoApplication.java
│   └── resources/
│       └── application.properties
└── test/
    └── java/com/pedidos/
        └── DemoApplicationTests.java
```

## Pré-requisitos

- JDK 21
- Git (opcional, para clonar o repositório)

O projeto inclui o Maven Wrapper, então não é necessário instalar o Maven separadamente.

## Executar a aplicação

Na raiz do projeto, execute:

### Windows

```powershell
.\mvnw.cmd spring-boot:run
```

### Linux ou macOS

```bash
./mvnw spring-boot:run
```

A API ficará disponível em:

```text
http://localhost:8080
```

## Swagger UI

Com a aplicação rodando, abra:

[http://localhost:8080/swagger-ui/index.html](http://localhost:8080/swagger-ui/index.html)

No Swagger é possível executar os endpoints e visualizar as respostas HTTP.

## Endpoints

| Método | Endpoint | Descrição | Resposta de sucesso |
|---|---|---|---|
| `POST` | `/pedidos` | Cria um pedido | `201 Created` |
| `GET` | `/pedidos` | Lista os pedidos | `200 OK` |
| `GET` | `/pedidos/{id}` | Busca um pedido pelo ID | `200 OK` |
| `PATCH` | `/pedidos/{id}/status` | Atualiza o status do pedido | `200 OK` |
| `DELETE` | `/pedidos/{id}` | Exclui um pedido | `204 No Content` |

Pedidos não encontrados retornam `404 Not Found`. O envio de um cliente vazio no `POST` é rejeitado pela validação.

### Criar pedido

Requisição:

```http
POST /pedidos
Content-Type: application/json
```

Corpo:

```json
{
  "cliente": "Ana Souza"
}
```

Exemplo de resposta `201 Created`:

```json
{
  "id": 1,
  "cliente": "Ana Souza",
  "status": "EM_ANDAMENTO"
}
```

### Listar pedidos

```http
GET /pedidos
```

Exemplo de resposta:

```json
[
  {
    "id": 1,
    "cliente": "Ana Souza",
    "status": "EM_ANDAMENTO"
  }
]
```

### Buscar pedido por ID

```http
GET /pedidos/1
```

### Atualizar status

```http
PATCH /pedidos/1/status
Content-Type: application/json
```

O corpo deve ser um dos valores do enum `StatusPedido`, enviado como string JSON:

```json
"CONCLUIDO"
```

Status disponíveis:

- `PENDENTE`
- `EM_ANDAMENTO`
- `CONCLUIDO`
- `CANCELADO`

### Excluir pedido

```http
DELETE /pedidos/1
```

A resposta esperada é `204 No Content`, sem corpo.

## Testar manualmente pelo Swagger

1. Inicie a aplicação.
2. Abra o [Swagger UI](http://localhost:8080/swagger-ui/index.html).
3. Execute `POST /pedidos` com um cliente e anote o ID retornado.
4. Execute `GET /pedidos` e confirme que o pedido aparece.
5. Execute `GET /pedidos/{id}` usando o ID anotado.
6. Execute `PATCH /pedidos/{id}/status` com, por exemplo, `"CONCLUIDO"`.
7. Consulte novamente o pedido para conferir o status atualizado.
8. Execute `DELETE /pedidos/{id}` e confirme o status `204`.
9. Tente consultar o mesmo ID novamente; o esperado é `404`.
10. Opcionalmente, envie `{"cliente": ""}` no `POST` para verificar a validação, que deve responder `400 Bad Request`.

## Banco H2

O projeto usa H2 em memória. A configuração está em `src/main/resources/application.properties`.

Console H2:

[http://localhost:8080/h2-console](http://localhost:8080/h2-console)

Use estes dados para conectar:

- **JDBC URL:** `jdbc:h2:mem:pedidos`
- **Usuário:** `sa`
- **Senha:** deixe em branco

Como o banco é em memória, os dados são apagados quando a aplicação é encerrada ou reiniciada.

## Executar os testes automatizados

Na raiz do projeto:

### Windows

```powershell
.\mvnw.cmd test
```

### Linux ou macOS

```bash
./mvnw test
```

O teste existente verifica o carregamento do contexto da aplicação. Os testes automatizados específicos das regras do service e dos endpoints podem ser adicionados como evolução do projeto; os passos pelo Swagger são testes manuais.

## Objetivos de aprendizagem

Este projeto demonstra conceitos fundamentais de desenvolvimento de APIs:

- **Arquitetura em camadas / MVC:** separação entre controller, service e repository.
- **Repository Pattern:** acesso a dados por meio de `PedidoRepository`.
- **Injeção de dependência:** componentes fornecidos pelo Spring através do construtor.
- **REST:** uso de métodos HTTP, rotas, JSON e códigos de status.
- **Responsabilidade única (SRP):** cada camada possui uma função específica.

O foco é praticar o fluxo básico de pedidos — criar, salvar e consultar — antes de introduzir padrões ou abstrações adicionais.

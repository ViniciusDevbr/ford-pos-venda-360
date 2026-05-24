# Ford Pós-Venda 360

Projeto acadêmico para a sprint **Arquitetura Orientada a Serviços e Web Services**.

## Integrantes
Vinicius Henrique — RM556908

Enzo Dias — RM558225

Gustavo Pierre — RM558928

Gabriel Belo - RM551669

Laura Souza - 556320

## Problema
Após a venda do veículo, a Ford precisa manter o relacionamento com o cliente para aumentar revisões na rede autorizada, recompra, fidelidade e satisfação. O sistema centraliza dados da Ford Matriz, concessionárias, clientes, veículos, vendas, revisões, atendimentos e campanhas.

## Solução proposta
API RESTful para registrar operações de pós-venda e permitir que a Ford identifique clientes em risco de abandono, veículos próximos da revisão e concessionárias com melhor desempenho no relacionamento com clientes.

## Arquitetura
```mermaid
flowchart LR
    Client[Swagger/Postman/Front-end] --> Controller[Controllers REST]
    Controller --> Service[Services - Regras de negócio]
    Service --> Repository[Repositories JPA]
    Repository --> DB[(H2 Database)]
    Service --> Exceptions[Tratamento de erros]
```

## Camadas
- `controller`: endpoints REST e métodos HTTP.
- `service`: regras de negócio e serviços independentes.
- `repository`: acesso ao banco com Spring Data JPA.
- `model`: entidades JPA.
- `dto`: objetos de entrada/saída específicos.
- `exception`: tratamento global de erros.
- `config`: configuração do Swagger/OpenAPI.

## Tecnologias
- Java 17
- Spring Boot
- Spring Web
- Spring Data JPA
- Bean Validation
- H2 Database
- Flyway Migration
- Swagger/OpenAPI
- Maven

## Como executar
1. Abra o projeto em uma IDE.
2. Execute:
```bash
mvn spring-boot:run
```
3. Acesse o Swagger:
```text
http://localhost:8080/swagger-ui.html
```
4. Acesse o H2 Console:
```text
http://localhost:8080/h2-console
JDBC URL: jdbc:h2:mem:fordposvenda
User: sa
Password: vazio
```

## Endpoints CRUD
- `GET /api/clientes`
- `POST /api/clientes`
- `GET /api/clientes/{id}`
- `PUT /api/clientes/{id}`
- `DELETE /api/clientes/{id}`

O mesmo padrão existe para:
- `/api/veiculos`
- `/api/concessionarias`
- `/api/funcionarios`
- `/api/vendas`
- `/api/revisoes`
- `/api/atendimentos`
- `/api/campanhas`

## Endpoints de negócio
- `GET /api/clientes/risco-abandono`
- `GET /api/veiculos/revisao-proxima`
- `GET /api/clientes/{id}/historico`
- `GET /api/concessionarias/ranking-pos-venda`
- `POST /api/clientes/{id}/adicionar-pontos`

## Exemplo: adicionar pontos
```json
{
  "pontos": 300,
  "motivo": "Revisão realizada na concessionária"
}
```

## Exemplo: cadastrar cliente
```json
{
  "nome": "João Almeida",
  "cpf": "44444444444",
  "email": "joao@email.com",
  "telefone": "11999990004",
  "endereco": "São Paulo - SP",
  "statusFidelidade": "Bronze",
  "pontosFidelidade": 0
}
```

## Critérios atendidos

### Integração por Web Services
- API RESTful.
- Métodos HTTP corretos: GET, POST, PUT e DELETE.
- JSON como padrão de comunicação.
- Swagger como contrato dos endpoints.

### Arquitetura Orientada a Serviços
- Organização modular por camadas.
- Services independentes e reutilizáveis.
- Separação clara entre apresentação, regra de negócio e dados.

### Padrões e boas práticas
- REST, JSON, validações com Bean Validation.
- Tratamento global de exceções com `@RestControllerAdvice`.
- Status HTTP adequados.

### Banco de dados
- H2 Database.
- Spring Data JPA.
- Controle de migração com Flyway.
- Dados iniciais para teste.

## Conclusão
O Ford Pós-Venda 360 ajuda a Ford a acompanhar o cliente depois da compra, melhorar o relacionamento com concessionárias, identificar riscos de abandono e criar ações de fidelização.

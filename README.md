# API Pagamentos

API Spring Boot responsavel por consumir os pedidos publicados no RabbitMQ pela `api-pedidos`, processar um pagamento fake e gravar o historico em um banco de dados MySQL.

## Tecnologias

- Java 21
- Spring Boot 4.0.6
- Spring Web
- Spring Data JPA
- MySQL
- Lombok
- RabbitMQ
- Swagger / OpenAPI

## Integracao com a api-pedidos

A `api-pedidos` publica mensagens na fila RabbitMQ `pedidos` usando as credenciais `coti/coti`.

Mensagem esperada:

```json
{
  "id": 1,
  "dataHora": "2026-06-20T12:00:00",
  "valor": 150.0,
  "cliente": "Cliente Exemplo",
  "descricao": "Pedido de teste",
  "tipoPagamento": "CARTAO"
}
```

O worker `PedidoMessageConsumer` le essa mensagem, executa uma regra fake e grava o resultado na tabela `pagamentos`.

Regra fake:

- `APROVADO`: valor maior que zero e menor ou igual a 10000.
- `RECUSADO`: valor nulo, menor ou igual a zero, ou maior que 10000.

## Como executar

Suba os containers:

```bash
docker compose up -d
```

Se voce ja estiver com o RabbitMQ da `api-pedidos` em execucao, suba apenas o MySQL para evitar conflito na porta `5672`:

```bash
docker compose up -d mysql
```

Execute a aplicacao:

```bash
mvn spring-boot:run
```

URLs:

- API Pagamentos: `http://localhost:8085`
- Swagger: `http://localhost:8085/swagger-ui.html`
- RabbitMQ Management: `http://localhost:15672` (`coti/coti`)
- MySQL: `localhost:3306` (`coti/coti`)

## Endpoints

- `GET /api/v1/pagamentos`
- `GET /api/v1/pagamentos/intervalo?dataInicio=2026-06-20T00:00:00&dataFim=2026-06-20T23:59:59`

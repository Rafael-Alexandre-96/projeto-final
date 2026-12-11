# Arquitetura

## Visão geral

O MovieFlix é composto por uma aplicação operacional, uma camada de proxy e um fluxo analítico em containers Docker.

```mermaid
flowchart TB
    subgraph Host[Docker Host]
        User[Cliente] -->|HTTP :8080| Nginx[Nginx]

        subgraph Operacional
            Nginx -->|Proxy| API[API Spring Boot]
            API --> DB[(PostgreSQL movieflix)]
        end

        subgraph Analitico[Arquitetura de dados]
            ETL[ETL Python] -->|Leitura| DB
            ETL -->|Snapshots CSV| Lake[(Data Lake)]
            ETL -->|Carga| DW[(PostgreSQL DW movieflix_dw)]
            DW --> Mart[Data Mart schema dm]
        end
    end
```

## Componentes

### Aplicação

- Spring Boot 4.2 com Java 21.
- Spring Web MVC para endpoints REST.
- Spring Data JPA para persistência.
- PostgreSQL como banco operacional.
- Flyway para migrações e dados iniciais.
- Actuator para health check.

### Proxy reverso

O Nginx recebe requisições externas na porta 8080 do host e encaminha ao serviço `app` na porta interna 8080.

### Bancos PostgreSQL

- `db`: dados operacionais da aplicação.
- `db-dw`: dados tratados e vistas analíticas.

### ETL

O serviço `python-elt` executa continuamente:

1. Extrai filmes, usuários e avaliações da base operacional.
2. Salva snapshots em `data-lake/*.csv`.
3. Normaliza e valida os dados.
4. Recarrega dimensões e fatos no Data Warehouse.

### Data Lake, Data Warehouse e Data Mart

- Data Lake: arquivos CSV em volume compartilhado.
- Data Warehouse: schemas `dw` e tabelas dimensionais/fatos.
- Data Mart: schema `dm` com views orientadas às perguntas de negócio.

## Comunicação entre containers

Todos os containers usam a rede criada pelo Docker Compose. A comunicação ocorre pelos nomes dos serviços:

- `app -> db`
- `python-elt -> db`
- `python-elt -> db-dw`
- `proxy -> app`

## Persistência

Docker volumes preservam dados entre reinícios:

- `pgdata`: banco operacional.
- `pgdata-dw`: warehouse.
- `data-lake`: snapshots CSV.

## Segurança e configuração

Credenciais e URLs são configuradas por variáveis de ambiente no Compose. Em produção, recomenda-se usar secrets ou variáveis protegidas em vez de valores fixos no repositório.

# MovieFlix Analytics

Plataforma de cadastro e avaliação de filmes, com API Spring Boot, proxy Nginx, banco operacional PostgreSQL, ETL em Python, Data Warehouse e Data Mart.

## Principais recursos

- API REST em Java 21 e Spring Boot.
- Banco PostgreSQL para dados da aplicação.
- Nginx como proxy reverso na porta 8080.
- Pipeline ETL periódico em Python.
- Segundo PostgreSQL como Data Warehouse.
- Visões SQL no Data Mart para análises de negócio.
- Docker Compose para execução integrada.
- GitHub Actions para testes, build e publicação no Docker Hub.

## Arquitetura resumida

```mermaid
flowchart LR
    User[Usuário] --> Nginx[Nginx :8080]
    Nginx --> API[MovieFlix API :8080]
    API --> PGApp[(PostgreSQL - movieflix)]
    ETL[ETL Python] --> PGApp
    ETL --> DataLake[(Data Lake - CSV)]
    ETL --> PGDW[(PostgreSQL DW - movieflix_dw)]
    PGDW --> Mart[Visões Data Mart]
```

## Quick Start

Pré-requisitos:

- Docker Desktop com Docker Compose.
- Git.

```powershell
docker compose up --build -d
docker compose ps
```

Acesse:

- Aplicação via Nginx: http://localhost:8080
- Health check: http://localhost:8080/actuator/health
- PostgreSQL da aplicação: `localhost:5001`
- PostgreSQL do warehouse: `localhost:5000`

Para encerrar:

```powershell
docker compose down -v
```

## Containers

| Serviço | Tecnologia | Função |
|---|---|---|
| `app` | Java 21 / Spring Boot | API REST e conexão com dados operacionais |
| `proxy` | Nginx | Proxy reverso público |
| `db` | PostgreSQL 16 | Banco operacional `movieflix` |
| `db-dw` | PostgreSQL 16 | Banco analítico `movieflix_dw` |
| `python-elt` | Python 3.12 | Extração, Data Lake, transformação e carga |

## Dados

Os CSVs do Data Lake ficam em `data-lake/`. O ETL executa periodicamente e transforma dados em dimensões e fatos dentro do schema `dw`. O `database/warehouse.sql` cria os schemas e views do Data Mart no schema `dm`.

Exemplos de consultas:

```sql
SELECT * FROM dm.ranking_top_five_movies;
SELECT * FROM dm.ranking_top_one_genre;
SELECT * FROM dm.rating_country;
```

## Pipeline CI/CD

O workflow `.github/workflows/ci-cd.yml` executa:

1. Checkout e configuração do Java 21.
2. Testes Maven.
3. Build das imagens API e ETL.
4. Inicialização do projeto completo.
5. Smoke test da API e validação dos containers.
6. Push das imagens para o Docker Hub na branch `main`.

Secrets necessários no GitHub:

- `DOCKERHUB_USER`
- `DOCKERHUB_TOKEN`

## Documentação detalhada

- [Arquitetura](DOCS/ARQUITETURA.md)
- [Instalação e execução](DOCS/EXECUCAO.md)
- [API](DOCS/API.md)
- [Arquitetura de dados](DOCS/DADOS.md)
- [Pipeline CI/CD](DOCS/CICD.md)

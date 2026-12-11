# Arquitetura de dados

## Fluxo

```mermaid
flowchart LR
    DB[(Banco operacional)] --> Extract[Extração]
    Extract --> Lake[Data Lake CSV]
    Lake --> Transform[Transformação]
    Transform --> DW[(Data Warehouse)]
    DW --> DM[Data Mart Views]
```

## 1. Banco operacional

O PostgreSQL `movieflix` contém os dados usados pela API:

- Filmes.
- Usuários.
- Avaliações.

As migrações ficam em `movieflix-api/src/main/resources/db/migration`.

## 2. Data Lake

O ETL gera snapshots em `data-lake`:

- `movies.csv`
- `users.csv`
- `ratings.csv`

Os arquivos são substituídos por versões temporárias concluídas, reduzindo snapshots parcialmente escritos.

## 3. Data Warehouse

O PostgreSQL `movieflix_dw` usa o schema `dw`:

- `dw.dim_movie`
- `dw.dim_user`
- `dw.fact_rating`

O script `database/warehouse.sql` cria o schema e os objetos analíticos na inicialização do banco.

## 4. Data Mart

O schema `dm` contém views de negócio:

- Ranking de filmes por gênero.
- Ranking geral de filmes.
- Nota média por faixa etária.
- Avaliações por país.
- Top 5 filmes.
- Gênero com melhor avaliação.
- País com mais avaliações.

## Consultas

```sql
SELECT * FROM dm.ranking_top_five_movies;
SELECT * FROM dm.ranking_top_one_genre;
SELECT * FROM dm.ranking_top_one_country;
SELECT * FROM dm.rating_age;
SELECT * FROM dm.rating_country;
```

## Ciclo do ETL

O intervalo padrão é configurado por `ETL_INTERVAL_SECONDS=300`. O processo tenta novamente a operação quando encontra uma falha, evitando que a falha temporária encerre o container.

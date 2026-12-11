import os
import time
import logging

from pathlib import Path

import pandas as pd

from sqlalchemy import create_engine, text


# ==========================================
# CONFIGURAÇÕES
# ==========================================

logging.basicConfig(
  level=logging.INFO,
  format="%(asctime)s %(levelname)s %(message)s"
)

SOURCE_DATABASE_URL = os.environ["SOURCE_DATABASE_URL"]
DW_DATABASE_URL = os.environ["DW_DATABASE_URL"]

DATA_LAKE_PATH = Path(
  os.getenv("DATA_LAKE_PATH", "/app/data-lake")
)

INTERVAL = int(
  os.getenv("ETL_INTERVAL_SECONDS", "300")
)

source_engine = create_engine(
  SOURCE_DATABASE_URL,
  pool_pre_ping=True
)

dw_engine = create_engine(
  DW_DATABASE_URL,
  pool_pre_ping=True
)

DATA_LAKE_PATH.mkdir(
  parents=True,
  exist_ok=True
)


# ==========================================
# 1. EXTRAÇÃO
# ==========================================

def extract():

  logging.info("Iniciando extração")

  movies = pd.read_sql(
    text("""
         SELECT
             id AS movie_id,
             titulo AS title,
             genero AS genre,
             ano AS release_year
         FROM filme
         """),
    source_engine
  )

  users = pd.read_sql(
    text("""
         SELECT
             id AS user_id,
             nome AS name,
             pais AS country,
             idade AS age
         FROM usuario
         """),
    source_engine
  )

  ratings = pd.read_sql(
    text("""
         SELECT
             id AS rating_id,
             usuario_id AS user_id,
             filme_id AS movie_id,
             rating AS rating,
             data_avaliacao AS created_at
         FROM avaliacao
         """),
    source_engine
  )

  return movies, users, ratings


# ==========================================
# 2. DATA LAKE
# ==========================================

def save_data_lake(movies, users, ratings):

  logging.info("Salvando dados brutos no Data Lake")

  datasets = {
    "movies": movies,
    "users": users,
    "ratings": ratings
  }

  # Cada execução substitui os snapshots anteriores.
  for name, dataframe in datasets.items():

    destination = DATA_LAKE_PATH / f"{name}.csv"
    temporary = DATA_LAKE_PATH / f"{name}.csv.tmp"

    dataframe.to_csv(
      temporary,
      index=False
    )

    os.replace(temporary, destination)

  logging.info("Data Lake atualizado")


# ==========================================
# 3. TRANSFORMAÇÃO
# ==========================================

def transform():

  logging.info("Transformando dados")

  movies = pd.read_csv(
    DATA_LAKE_PATH / "movies.csv",
    dtype={"movie_id": str}
  )

  users = pd.read_csv(
    DATA_LAKE_PATH / "users.csv"
  )

  ratings = pd.read_csv(
    DATA_LAKE_PATH / "ratings.csv",
    dtype={"movie_id": str}
  )

  movies = movies.drop_duplicates(
    subset=["movie_id"]
  )

  users = users.drop_duplicates(
    subset=["user_id"]
  )

  ratings = ratings.drop_duplicates(
    subset=["rating_id"]
  )

  movies["release_year"] = pd.to_numeric(
    movies["release_year"],
    errors="coerce"
  )

  movies["release_year"] = (
    movies["release_year"]
    .astype("Int64")
  )

  ratings["rating"] = pd.to_numeric(
    ratings["rating"],
    errors="coerce"
  )

  ratings = ratings[
    ratings["rating"].between(1, 5)
  ]

  ratings = ratings[
    ratings["user_id"].isin(users["user_id"])
    &
    ratings["movie_id"].isin(movies["movie_id"])
    ]

  return movies, users, ratings


# ==========================================
# 4. DATA WAREHOUSE
# ==========================================

def load_warehouse(movies, users, ratings):

  logging.info("Atualizando Data Warehouse")

  # Carga completa transacional.
  # Não usar replace no to_sql, pois isso
  # removeria as tabelas e suas constraints.

  with dw_engine.begin() as connection:

    connection.execute(
      text("""
           TRUNCATE TABLE
               dw.fact_rating,
               dw.dim_movie,
               dw.dim_user
           """)
    )

    movies.to_sql(
      "dim_movie",
      connection,
      schema="dw",
      if_exists="append",
      index=False
    )

    users.to_sql(
      "dim_user",
      connection,
      schema="dw",
      if_exists="append",
      index=False
    )

    ratings.to_sql(
      "fact_rating",
      connection,
      schema="dw",
      if_exists="append",
      index=False
    )

  logging.info("Data Warehouse atualizado")


# ==========================================
# PIPELINE
# ==========================================

def execute_pipeline():

  logging.info("Iniciando pipeline ETL")

  movies, users, ratings = extract()

  save_data_lake(
    movies,
    users,
    ratings
  )

  movies, users, ratings = transform()

  load_warehouse(
    movies,
    users,
    ratings
  )

  logging.info("Pipeline finalizado com sucesso")


# ==========================================
# SCHEDULER
# ==========================================

if __name__ == "__main__":

  while True:

    try:
      execute_pipeline()

    except Exception:
      logging.exception(
        "Erro durante processamento ETL"
      )

    time.sleep(INTERVAL)
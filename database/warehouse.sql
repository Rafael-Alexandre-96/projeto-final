CREATE SCHEMA IF NOT EXISTS dw;
CREATE SCHEMA IF NOT EXISTS dm;

CREATE TABLE dw.dim_movie (
    movie_id BIGINT PRIMARY KEY,
    title VARCHAR(100),
    genre VARCHAR(100),
    release_year INT
);

CREATE TABLE dw.dim_user (
    user_id BIGINT PRIMARY KEY,
    name VARCHAR(100),
    country VARCHAR(100),
    age BIGINT
);

CREATE TABLE dw.fact_rating (
    rating_id BIGINT PRIMARY KEY,
    user_id BIGINT REFERENCES dw.dim_user(user_id),
    movie_id BIGINT REFERENCES dw.dim_movie(movie_id),
    rating DOUBLE PRECISION,
    created_at TIMESTAMP
);

-- Top 10 filmes mais bem avaliados por gênero

CREATE OR REPLACE VIEW dm.ranking_top_ten_genre_movies AS
WITH movie_ranking AS (
    SELECT
        m.genre,
        m.movie_id,
        m.title,
        ROUND(AVG(r.rating)::numeric, 2) AS media,
        COUNT(r.rating) AS total_ratings,
        ROW_NUMBER() OVER (
            PARTITION BY m.genre
            ORDER BY AVG(r.rating) DESC, COUNT(r.rating) DESC
            ) AS rn
    FROM dw.dim_movie m
             JOIN dw.fact_rating r
                  ON m.movie_id = r.movie_id
    GROUP BY
        m.genre,
        m.movie_id,
        m.title
)
SELECT
    genre,
    movie_id,
    title,
    media,
    total_ratings
FROM movie_ranking
WHERE rn <= 10
ORDER BY genre, rn;

-- Ranking de Todos Filmes Cadastrados

CREATE OR REPLACE VIEW dm.ranking_movies AS
SELECT
    m.movie_id,
    m.title,
    ROUND(AVG(r.rating)::numeric, 2) AS media,
    COUNT(*) AS total_ratings
FROM dw.fact_rating r
JOIN dw.dim_movie m ON m.movie_id = r.movie_id
GROUP BY m.movie_id, m.title
ORDER BY media DESC;

-- Nota média por faixa etária dos usuários

CREATE OR REPLACE VIEW dm.rating_age AS
SELECT
    CONCAT(
            FLOOR(age / 10) * 10,
            ' - ',
            FLOOR(age / 10) * 10 + 9
    ) AS faixa_etaria,
    ROUND(AVG(r.rating)::numeric, 2) AS nota_media,
    COUNT(*) AS total_avaliacoes
FROM dw.fact_rating r
JOIN dw.dim_user u ON r.user_id = u.user_id
GROUP BY FLOOR(age / 10)
ORDER BY FLOOR(age / 10);

-- Número de avaliações por país

CREATE OR REPLACE VIEW dm.rating_country AS
SELECT
    u.country,
    COUNT(*) AS total_ratings
FROM dw.fact_rating r
JOIN dw.dim_user u ON u.user_id = r.user_id
GROUP BY u.country
ORDER BY total_ratings DESC;

-- Quais os 5 filmes mais populares?

CREATE OR REPLACE VIEW dm.ranking_top_five_movies AS
SELECT
    m.movie_id,
    m.title,
    ROUND(AVG(r.rating)::numeric, 2) AS media,
    COUNT(*) AS total_ratings
FROM dw.fact_rating r
JOIN dw.dim_movie m ON m.movie_id = r.movie_id
GROUP BY m.movie_id, m.title
ORDER BY media desc
LIMIT 5;

-- Qual gênero tem a melhor avaliação média?

CREATE OR REPLACE VIEW dm.ranking_top_one_genre AS
SELECT
    m.genre,
    ROUND(AVG(r.rating)::numeric, 2) AS media,
    COUNT(*) AS total_ratings
FROM dw.fact_rating r
JOIN dw.dim_movie m ON m.movie_id = r.movie_id
GROUP BY m.genre
ORDER BY media desc
LIMIT 1;

-- Qual país assiste mais filmes?

CREATE OR REPLACE VIEW dm.ranking_top_one_country AS
SELECT
    u.country,
    COUNT(*) AS total_ratings
FROM dw.fact_rating r
JOIN dw.dim_user u ON u.user_id = r.user_id
GROUP BY u.country
ORDER BY (total_ratings) DESC
LIMIT 1;
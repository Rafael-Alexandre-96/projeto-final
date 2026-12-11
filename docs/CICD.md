# Pipeline CI/CD

Arquivo: `.github/workflows/ci-cd.yml`.

## Gatilhos

- `push` na branch `main`.
- `pull_request` em qualquer branch.

## Etapas

```mermaid
flowchart LR
    Checkout[Checkout] --> Java[Java 21]
    Java --> Tests[Testes Maven]
    Tests --> Build[Build API e ETL]
    Build --> Compose[Docker Compose]
    Compose --> Smoke[Smoke test]
    Smoke --> Login[Login Docker Hub]
    Login --> Push[Push API e ETL]
```

### 1. Checkout e Java

Configura Temurin Java 21 e Maven Cache.

### 2. Testes

Executa:

```shell
cd movieflix-api
sh ./mvnw -B verify
```

### 3. Build das imagens

Constrói localmente:

- `movieflix-api:<sha>`
- `movieflix-etl:<sha>`

### 4. Projeto completo

Executa `docker compose up -d --build --wait`, iniciando bancos, API, ETL, volumes e Nginx.

### 5. Smoke test

Valida:

- Endpoint `/actuator/health` pela porta `8080`.
- Container da API em execução.
- Container do ETL em execução.

Em caso de falha, os logs e o estado dos containers são exibidos.

### 6. Docker Hub

Somente em `push` para `main`, autentica e publica:

- `${DOCKERHUB_USER}/movieflix-api`
- `${DOCKERHUB_USER}/movieflix-etl`

Cada imagem recebe tag pelo SHA do commit e `latest`.

## Secrets

Configure em **Settings → Secrets and variables → Actions**:

| Secret | Uso |
|---|---|
| `DOCKERHUB_USER` | Usuário Docker Hub |
| `DOCKERHUB_TOKEN` | Token de acesso Docker Hub |

O login e o push não executam em Pull Requests.

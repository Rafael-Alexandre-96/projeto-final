# Instalação e execução

## Pré-requisitos

- Docker Desktop ou Docker Engine.
- Docker Compose v2.
- Git.
- Opcional: Java 21 e Maven para desenvolvimento local sem Docker.

## Executar o projeto completo

Na raiz do repositório:

```powershell
docker compose up --build -d
docker compose ps
```

A primeira execução cria os bancos, volumes, imagens e tabelas.

## Verificar aplicação

```powershell
curl http://localhost:8080/actuator/health
docker compose logs -f app
```

Resposta esperada do health check:

```json
{"status":"UP"}
```

## Verificar ETL

```powershell
docker compose logs -f python-elt
```

O container registra extração, atualização do Data Lake e carga no warehouse.

## Consultar os bancos

### Banco operacional

```powershell
docker exec -it postgres-api psql -U movieflix -d movieflix
```

### Data Warehouse

```powershell
docker exec -it postgres-datawarehouse psql -U movieflix -d movieflix_dw
```

## Executar a API localmente

```powershell
cd movieflix-api
.\mvnw.cmd spring-boot:run
```

Por padrão, a aplicação tenta usar PostgreSQL em `localhost:5001`.

## Executar somente testes

```powershell
cd movieflix-api
.\mvnw.cmd verify
```

## Parar e limpar

```powershell
docker compose down
```

Remove bancos e Data Lake também:

```powershell
docker compose down -v
```

## Build individual das imagens

```powershell
docker build -t movieflix-api:latest ./movieflix-api
docker build -t movieflix-etl:latest ./movieflix-etl
```

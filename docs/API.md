# API MovieFlix

A API é exposta pelo Nginx em `http://localhost:8080`.

## Endpoints de infraestrutura

| Método | Caminho | Descrição |
|---|---|---|
| GET | `/actuator/health` | Estado da aplicação |

## Recursos REST

A implementação está organizada em controllers para usuários, filmes e avaliações. Consulte os controllers em `movieflix-api/src/main/java/com/ada/movieflix/controller` para obter os contratos atuais.

## Health check

```powershell
curl http://localhost:8080/actuator/health
```

Exemplo de resposta:

```json
{"status":"UP"}
```

## Persistência

- `Filme`: informações sobre títulos, gênero e ano.
- `Usuario`: nome, país e idade.
- `Avaliacao`: relação entre usuário e filme, nota e data.

As entidades e relacionamentos estão em:

- `entity/Filme.java`
- `entity/Usuario.java`
- `entity/Avaliacao.java`

## Dados iniciais

O Flyway executa scripts em `movieflix-api/src/main/resources/db/migration` para criar e popular o banco operacional.

## Porta

A API usa internamente a porta `8080`. O serviço `proxy` encaminha o tráfego externo da mesma porta ao serviço `app`.

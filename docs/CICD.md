# GitHub Actions – CI/CD Java

Workflow: Testes JUnit com Maven → build da imagem → smoke test em `/actuator/health` → push para o Docker Hub (só na `main`).

## Como usar no seu repositório

1. No GitHub: **Settings > Secrets and variables > Actions**
   - `DOCKERHUB_USER` = seu usuário do Docker Hub
   - `DOCKERHUB_TOKEN` = Access Token criado em Docker Hub > Account settings > Personal access tokens
2. Faça um push na `main` e acompanhe a aba **Actions**.
3. **Settings > Branches**: exija o check `build-test-push` verde antes do merge.
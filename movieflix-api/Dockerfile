# ==========================================
# BUILD
# ==========================================
FROM maven:3.9-eclipse-temurin-21 AS build

WORKDIR /app

# Copia primeiro o pom para aproveitar o cache
COPY pom.xml .

# Baixa as dependências antes de copiar o código
RUN mvn -B dependency:go-offline

# Copia o código-fonte
COPY src ./src

# Compila e executa os testes
RUN mvn -B clean package


# ==========================================
# FINAL
# ==========================================
FROM eclipse-temurin:21-jre

WORKDIR /app

# Copia o JAR gerado
COPY --from=build /app/target/*.jar /app/app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "/app/app.jar"]

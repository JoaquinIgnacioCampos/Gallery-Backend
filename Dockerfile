# Etapa 1: compila el proyecto con Maven y JDK 17.
FROM eclipse-temurin:17-jdk AS build
WORKDIR /app
COPY .mvn/ .mvn/
COPY mvnw pom.xml ./
# Primero solo las dependencias: mientras el pom no cambie, esta capa queda en cache y el build es mucho mas rapido.
RUN --mount=type=cache,target=/root/.m2 ./mvnw -B -q dependency:go-offline
COPY src/ src/
# Los tests corren en CI (necesitan Docker), no al construir la imagen.
RUN --mount=type=cache,target=/root/.m2 ./mvnw -B -q -DskipTests package \
    && cp target/Gallery-*.jar /app/app.jar

# Etapa 2: la imagen final solo lleva el JRE y el jar, sin codigo fuente ni Maven.
FROM eclipse-temurin:17-jre
WORKDIR /app
# curl lo usa el healthcheck de docker-compose.
RUN apt-get update && apt-get install -y --no-install-recommends curl && rm -rf /var/lib/apt/lists/* \
    && useradd --system --no-create-home gallery
COPY --from=build /app/app.jar app.jar
USER gallery
EXPOSE 8080
# Toda la configuracion llega por variables de entorno (ver docker-compose.yml): la imagen no lleva secretos.
ENTRYPOINT ["java", "-jar", "app.jar"]

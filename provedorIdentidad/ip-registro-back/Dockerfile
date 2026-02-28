# Este Dockerfile usa "multi-stage builds" para aligerar drásticamente
# el tamaño de la imagen en ejcución, incluyendo Maven sólo para compilar
# Ver https://docs.docker.com/develop/develop-images/multistage-build/)

# Fase de construcción
FROM maven:3.9.9-eclipse-temurin-11 AS build

# Copiar código fuente y manifiesto pom.xml
WORKDIR /code
COPY src ./src
COPY pom.xml .

# Construir paquete
RUN mvn package -DskipTests;

# Fase de ejecución
FROM eclipse-temurin:11-jre

ENV SERVER_PORT 5000
ENV JAR_FILE ip-registro-back-0.0.1-SNAPSHOT-fat.jar

USER root 
RUN echo "America/Mexico_City" > /etc/timezone

COPY --from=build /code/target/$JAR_FILE .

EXPOSE 5000

# Se usa "sh -c" para sortear esta limitante: https://github.com/docker/docker/issues/5509 - variable not expanded
ENTRYPOINT ["sh", "-c"]

# Opciones recomendadas por autor de la imagen: https://hub.docker.com/_/openjdk
CMD ["java -jar $JAR_FILE -id ipRegistroBack --redirect -output"]

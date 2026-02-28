# Este Dockerfile usa "multi-stage builds" para aligerar drásticamente
# el tamaño de la imagen en ejecución, incluyendo Maven sólo para compilar
# Ver https://docs.docker.com/develop/develop-images/multistage-build/)

# Fase de construcción
FROM maven:3.9.9-eclipse-temurin-11 AS build

# Copiar código fuente y manifiesto pom.xml
WORKDIR /code
COPY settings-ci.xml /root/.m2/settings.xml
COPY src ./src
COPY pom.xml .

ARG REPOSITORY_VALUE
ENV REPOSITORY_VALUE ${REPOSITORY_VALUE:-http://sfp-wfds8:8083/repository}

# Construir paquete
RUN mvn package -DskipTests;

# Fase de ejecución
FROM eclipse-temurin:11-jre

ENV SERVER_PORT 5000
ENV JAR_FILE ValActividadAnualAnt-1.0-fat.jar

USER root
RUN echo "America/Mexico_City" > /etc/timezone

COPY --from=build /code/target/$JAR_FILE .

EXPOSE 5000

# Se usa "sh -c" para sortear esta limitante: https://github.com/docker/docker/issues/5509 - variable not expanded
ENTRYPOINT ["sh", "-c"]
CMD ["java -jar $JAR_FILE -id valActividadAnualAnt --redirect -output"]


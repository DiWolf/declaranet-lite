# Este Dockerfile usa "multi-stage builds" para aligerar drásticamente
# el tamaño de la imagen en ejcución, incluyendo Maven sólo para compilar
# Ver https://docs.docker.com/develop/develop-images/multistage-build/)

# Fase de construcción
FROM maven:3.9.9-eclipse-temurin-11 AS build

# 
WORKDIR /code
COPY settings-ci.xml /root/.m2/settings.xml
COPY src ./src
COPY pom.xml .

ARG REPOSITORY_VALUE
ENV REPOSITORY_VALUE ${REPOSITORY_VALUE:-http://sfp-wfds8:8083/repository}

# Construir paquete
RUN mvn package;

# Fase de ejecución
FROM eclipse-temurin:11-jre

ENV SERVER_PORT 5000
ENV JAR_FILE ValIdsDecla-1.0-fat.jar

USER root
RUN echo "America/Mexico_City" > /etc/timezone

COPY --from=build /code/target/$JAR_FILE .

EXPOSE 5000

ENTRYPOINT ["sh", "-c"]
CMD ["java -jar $JAR_FILE -id ValIdsDecla --redirect -output"]

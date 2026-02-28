# Stage 1: Build Utils-Validador-SFP into Maven local repo; also install lowagie itext (jasperreports transitive dep)
FROM maven:3.9.9-eclipse-temurin-11 AS build-lib
WORKDIR /code
COPY settings-ci.xml /root/.m2/settings.xml
COPY librerias/Utils-Validador-SFP /code/Utils-Validador-SFP
RUN mvn -f /code/Utils-Validador-SFP/pom.xml install -Dmaven.test.skip=true -q
COPY librerias/com/lowagie/itext/2.1.7.js7/ /tmp/itext-libs/
RUN mvn install:install-file -Dfile=/tmp/itext-libs/itext-2.1.7.js7.jar \
    -DpomFile=/tmp/itext-libs/itext-2.1.7.js7.pom \
    -DgroupId=com.lowagie -DartifactId=itext -Dversion=2.1.7.js7 -Dpackaging=jar -q

# Stage 2: Build application using the installed library
FROM maven:3.9.9-eclipse-temurin-11 AS build-app
WORKDIR /code
COPY settings-ci.xml /root/.m2/settings.xml
COPY --from=build-lib /root/.m2/repository /root/.m2/repository
ARG REPOSITORY_VALUE
ENV REPOSITORY_VALUE ${REPOSITORY_VALUE:-http://sfp-wfds8:8083/repository}
COPY ServicioImpresion/src ./src
COPY ServicioImpresion/pom.xml .
RUN mvn package -Dmaven.test.skip=true -q

# Stage 3: Runtime
FROM eclipse-temurin:11-jre
RUN apt-get update && apt-get install -y --no-install-recommends fontconfig fonts-dejavu-core && rm -rf /var/lib/apt/lists/*
ENV SERVER_PORT 5000
ENV JAR_FILE ServicioImpresion-1.0-fat.jar
USER root
RUN echo "America/Mexico_City" > /etc/timezone
COPY --from=build-app /code/target/$JAR_FILE .
COPY --from=build-app /code/src/main/resources/reportes ./reportes
RUN chmod -R 777 /reportes
EXPOSE 5000
ENTRYPOINT ["sh", "-c"]
CMD ["java -jar $JAR_FILE -id servicioImpresion --redirect -output"]

# Stage 1: Build custom libraries into Maven local repo
FROM maven:3.9.9-eclipse-temurin-11 AS build-lib
WORKDIR /code
COPY settings-ci.xml /root/.m2/settings.xml
COPY librerias/configuracionbasica /code/configuracionbasica
RUN mvn -f /code/configuracionbasica/pom.xml install -Dmaven.test.skip=true -q
COPY librerias/sfp-appiextension /code/sfp-appiextension
RUN mvn -f /code/sfp-appiextension/pom.xml install -Dmaven.test.skip=true -q

# Stage 2: Build application
FROM maven:3.9.9-eclipse-temurin-11 AS build-app
WORKDIR /code
COPY settings-ci.xml /root/.m2/settings.xml
COPY --from=build-lib /root/.m2/repository /root/.m2/repository
ARG REPOSITORY_VALUE
ENV REPOSITORY_VALUE ${REPOSITORY_VALUE:-http://sfp-wfds8:8083/repository}
COPY oper/OperBack/src ./src
COPY oper/OperBack/pom.xml .
RUN mvn package -Dmaven.test.skip=true -q

# Stage 3: Runtime
FROM eclipse-temurin:11-jre
ENV SERVER_PORT 5000
ENV JAR_FILE OperBack-1.0-fat.jar
USER root
RUN echo "America/Mexico_City" > /etc/timezone
COPY --from=build-app /code/target/$JAR_FILE .
EXPOSE 5000
ENTRYPOINT ["sh", "-c"]
CMD ["java -jar $JAR_FILE -id consultaPublica --redirect -output"]

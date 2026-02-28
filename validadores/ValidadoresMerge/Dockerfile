# Dockerfile para ValidadoresMerge
# Contexto de build: raíz del proyecto (context: .) porque necesita acceso a librerias/Utils-Validador-SFP
#
# Stage 1: Compila e instala Utils-Validador-SFP en repositorio local
# Stage 2: Compila ValidadoresMerge usando la librería instalada
# Stage 3: Imagen de runtime con solo el fat JAR

# ── Stage 1: librería ──────────────────────────────────────────────────────────
FROM maven:3.9.9-eclipse-temurin-11 AS build-lib

WORKDIR /code
COPY settings-ci.xml /root/.m2/settings.xml

# Instalar Utils-Validador-SFP en el repositorio local Maven
COPY librerias/Utils-Validador-SFP /code/Utils-Validador-SFP
RUN mvn -f /code/Utils-Validador-SFP/pom.xml \
        install -Dmaven.test.skip=true -q

# ── Stage 2: aplicación ────────────────────────────────────────────────────────
FROM maven:3.9.9-eclipse-temurin-11 AS build-app

WORKDIR /code
COPY settings-ci.xml /root/.m2/settings.xml

# Copiar el repositorio local construido en stage 1 (contiene Utils-Validador-SFP:1.3)
COPY --from=build-lib /root/.m2 /root/.m2

ARG REPOSITORY_VALUE
ENV REPOSITORY_VALUE ${REPOSITORY_VALUE:-http://sfp-wfds8:8083/repository}

COPY validadores/ValidadoresMerge/src ./src
COPY validadores/ValidadoresMerge/pom.xml .

RUN mvn package -Dmaven.test.skip=true -q

# ── Stage 3: runtime ───────────────────────────────────────────────────────────
FROM eclipse-temurin:11-jre

WORKDIR /app

ENV JAR_FILE validadores-merge-fat.jar

COPY --from=build-app /code/target/${JAR_FILE} .

# Puertos 8081–8105 (un validador por puerto)
EXPOSE 8081 8082 8083 8084 8085 8086 8087 8088 8089 8090 \
       8091 8092 8093 8094 8095 8096 8097 8098 8099 8100 \
       8101 8102 8103 8104 8105

ENTRYPOINT ["sh", "-c"]
CMD ["java $JAVA_OPTS -jar $JAR_FILE"]

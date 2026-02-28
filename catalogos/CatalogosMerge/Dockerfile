# Dockerfile para CatalogosMerge
# Contexto de build: raíz del proyecto (context: .) porque necesita acceso a librerias/UtilsCatalogo
#
# Stage 1: Compila e instala UtilsCatalogo en repositorio local
# Stage 2: Compila CatalogosMerge usando la librería instalada
# Stage 3: Imagen de runtime con solo el fat JAR

# ── Stage 1: librería ──────────────────────────────────────────────────────────
FROM maven:3.9.9-eclipse-temurin-11 AS build-lib

WORKDIR /code
COPY settings-ci.xml /root/.m2/settings.xml

# Instalar UtilsCatalogo en el repositorio local Maven
COPY librerias/UtilsCatalogo /code/UtilsCatalogo
RUN mvn -f /code/UtilsCatalogo/pom.xml \
        install -Dmaven.test.skip=true -q

# ── Stage 2: aplicación ────────────────────────────────────────────────────────
FROM maven:3.9.9-eclipse-temurin-11 AS build-app

WORKDIR /code
COPY settings-ci.xml /root/.m2/settings.xml

# Copiar el repositorio local construido en stage 1 (contiene UtilsCatalogo:1.0)
COPY --from=build-lib /root/.m2 /root/.m2

ARG REPOSITORY_VALUE
ENV REPOSITORY_VALUE ${REPOSITORY_VALUE:-http://sfp-wfds8:8083/repository}

COPY catalogos/CatalogosMerge/src ./src
COPY catalogos/CatalogosMerge/pom.xml .

RUN mvn package -Dmaven.test.skip=true -q

# ── Stage 3: runtime ───────────────────────────────────────────────────────────
FROM eclipse-temurin:11-jre

WORKDIR /app

ENV JAR_FILE catalogos-merge-fat.jar

COPY --from=build-app /code/target/${JAR_FILE} .

# Puertos 8101–8130 (un catálogo por puerto)
EXPOSE 8101 8102 8103 8104 8105 8106 8107 8108 8109 8110 \
       8111 8112 8113 8114 8115 8116 8117 8118 8119 8120 \
       8121 8122 8123 8124 8125 8126 8127 8128 8129 8130

ENTRYPOINT ["sh", "-c"]
CMD ["java $JAVA_OPTS -jar $JAR_FILE"]

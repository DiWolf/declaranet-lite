# DeclaraNet — Sistema de Declaración Patrimonial

Sistema de gestión de declaraciones patrimoniales para la Secretaría de la Función Pública (SFP), diseñado para su donación a gobiernos estatales.

---

## Arquitectura (estado actual)

| Componente | Versión |
|------------|---------|
| Java | 11 (openjdk:11-jre-slim) |
| Vert.x | **4.5.10** (migrado desde 3.x) |
| MongoDB | **7.0.30** — servidor externo (sin contenedor) |
| PostgreSQL | **17.8** — servidor externo (sin contenedor) |
| Docker Compose | v3.8+ |
| Kong API Gateway | 2.x declarativo |

### Contenedores en producción (21 total)

| Servicio | Puerto expuesto | Descripción |
|----------|----------------|-------------|
| `dnetfront` | 5000 | Frontend Angular — declaranet |
| `ip-front` | 4000 | Frontend Angular — proveedor de identidad |
| `kong-api-gateway` | 5120 (proxy), 5121 (admin) | API Gateway |
| `entes` | 5001 | Catálogo de entes (GraphQL) |
| `registrocumplimiento` | 5005 | Registro de cumplimiento |
| `catalogosmain` | 8101–8130 | **31 microservicios de catálogo consolidados** |
| `catalogosorigen` | — | Catálogos origen |
| `validadoresmain` | 8081–8105 | **25 microservicios validadores consolidados** |
| `guardadeclaracion` | — | Guarda declaración |
| `consultadeclaracion` | — | Consulta declaración |
| `iniciodeclaracion` | — | Inicio de declaración |
| `entereceptordecla` | — | Ente receptor |
| `recepcionfirma` | — | Recepción de firma |
| `validaciondeclaracion` | — | Validación de declaración |
| `ip-back` | — | Backend proveedor de identidad |
| `ip-registro-back` | — | Backend registro de identidad |
| `generadortokenkong` | — | Generador de tokens Kong |
| `mailsender` | — | Envío de correo |
| `servicioimpresion` | — | Servicio de impresión (JasperReports) |
| `precargahistorica` | — | Precarga histórica |
| `guardardeclaracionpdn` | — | Guarda declaración PDN (OMEXT) |

> **Nota:** Las bases de datos (MongoDB y PostgreSQL) corren en servidores externos y **no** se levantan como contenedores Docker.

---

## Requisitos previos

1. **Docker** 24+ y **Docker Compose** plugin v2
2. **Bases de datos externas configuradas y accesibles:**
   - MongoDB 7.0.30 con usuarios y bases de datos ya creados
   - PostgreSQL 17.8 con esquema inicializado desde `./scripts-bd/*.sql`
3. Archivo **`.env`** configurado (ver sección siguiente)
4. Claves JWT (`LLAVE_PRIVADA`, `LLAVE_PUBLICA`) generadas como par RSA
5. Librerías locales instaladas en Maven local (se instalan automáticamente durante el build de Docker):
   - `UtilsCatalogo:1.0`
   - `Utils-Validador-SFP:1.3`
   - Oracle JDBC `ojdbc6` (para PrecargaHistorica)
   - JasperReports itext `2.1.7.js7` (para ServicioImpresion)

---

## Obtener el código

```bash
git clone --recursive git@gitlab.funcionpublica.gob.mx:dnet/installation-manifest.git
cd installation-manifest
```

> Para clonar vía SSH se requiere llave pública configurada en GitLab.
> Ver [documentación GitLab SSH](https://docs.gitlab.com/ee/ssh/#gitlab-and-ssh-keys).

---

## Configuración

### 1. Archivo `.env`

```bash
cp .env.example .env
# editar con los valores reales
```

Variables críticas a configurar:

| Variable | Descripción |
|----------|-------------|
| `MONGO_HOST` / `MONGO_PORT` | Servidor MongoDB externo |
| `CAT_DNET_HOST` / `CAT_DNET_PORT` | Servidor PostgreSQL (catálogos) |
| `IP_DNET_HOST` / `IP_DNET_PORT` | Servidor PostgreSQL (identidad) |
| `LLAVE_PRIVADA` | Clave privada RSA (JWT) |
| `LLAVE_PUBLICA` | Clave pública RSA (JWT) |
| `IP_HOST_DOCKER` | IP del servidor donde corre Docker |
| `SECRET_KEY` | Secreto de aplicación para Kong/JWT |
| `KEY_API` | Llave para mutaciones del servicio de entes |
| `DOMINIO_FRONT_DECLARANET` | Dominio o IP:puerto del frontend |

> **Seguridad:** Nunca commitear el archivo `.env`. Está en `.gitignore`.

### 2. `librerias/config-dcla-sfp.html`

Reemplazar las referencias descritas dentro del archivo con los valores del entorno destino.

---

## Inicialización de bases de datos

Las bases de datos deben existir y estar accesibles antes del despliegue.

### PostgreSQL — Scripts de estructura

```bash
# Ejecutar como script (no línea a línea) desde el manejador de BD:
./scripts-bd/catalogos.sql      # Estructura de catálogos
./scripts-bd/identidad.sql      # Estructura de proveedor de identidad
```

### Registro inicial en PostgreSQL (identidad) — tabla `ip_aplicacion`

Esta tabla registra la aplicación cliente que el proveedor de identidad autorizará para emitir tokens JWT.
**Sin este registro el login no funcionará** — el servicio `ip-back` valida `secretkey` e `iss` en cada autenticación.

```sql
INSERT INTO public.ip_aplicacion (
    id_aplicacion,           -- PK generada por secuencia
    nombre,                  -- Nombre identificador de la app
    secretkey,               -- Secret compartido app ↔ Kong (mismo valor en kong.yml consumer)
    url,                     -- URL de callback post-login (redirect)
    dominio,                 -- Dominio del frontend (solo IP si es IP:puerto)
    obligatorio_curp_valida, -- 0 = no exigir validación CURP, 1 = exigirla
    firmado,                 -- 0 = sin firma electrónica, 1 = con firma
    iss,                     -- Issuer del JWT (debe coincidir con el consumer key en Kong)
    minutos                  -- Duración del token de sesión en minutos
)
VALUES (
    nextval('ip_aplicacion_id_aplicacion_seq'),
    'DECLARANET-CUSTER',
    '${SECRET_KEY}',
    'http://${DOMINIO_FRONT_DECLARANET}/system-log-in',
    '${DOMINIO_FRONT_DECLARANET}',
    0,
    0,
    'jwtdnet',
    15
);
```

Referencia de los valores:

| Columna | Valor ejemplo | Descripción |
|---------|--------------|-------------|
| `nombre` | `DECLARANET-CUSTER` | Nombre lógico de la aplicación |
| `secretkey` | `${SECRET_KEY}` | Misma cadena configurada en el consumer JWT de Kong |
| `url` | `http://${DOMINIO_FRONT_DECLARANET}/system-log-in` | Ruta exacta de callback; usar el valor completo del `.env` |
| `dominio` | `${DOMINIO_FRONT_DECLARANET}` | Solo la IP (sin puerto) si el frontend corre en IP:puerto |
| `obligatorio_curp_valida` | `0` | `1` si el estado requiere CURP validado contra RENAPO |
| `firmado` | `0` | `1` si se habilitará firma electrónica (e.firma SAT) |
| `iss` | `jwtdnet` | Debe coincidir con el `key` del consumer JWT en `kong.yml` |
| `minutos` | `15` | Vigencia del token; ajustar según política de seguridad |

---

## Despliegue

### Construir imágenes

```bash
docker compose build
# O en background (recomendado en VPS):
nohup docker compose build > build.log 2>&1 &
tail -f build.log
```

### Levantar el stack

```bash
docker compose up -d
docker compose ps          # verificar que todos estén "Up"
docker image prune -f      # limpiar capas intermedias
```

### Verificar salud

```bash
# Frontend accesible
curl -s -o /dev/null -w "%{http_code}" http://${IP_HOST_DOCKER}:5000

# Kong admin
curl -s http://${IP_HOST_DOCKER}:5121/status

# GraphQL entes
curl -s http://${IP_HOST_DOCKER}:5001/graphiql/
```

### Puertos expuestos al termino del despliegue

| Puerto | Servicio |
|--------|---------|
| `5000` | Frontend declaranet |
| `4000` | Frontend proveedor de identidad |
| `5120` | Kong API Gateway (proxy) |
| `5121` | Kong API Gateway (admin) |
| `5001` | Entes / GraphQL |
| `5005` | Registro de cumplimiento |

---

## Registros iniciales en MongoDB

### Colección `firmante100` (base de datos: declaranet)

```json
{
    "_id": "60186eef61969c5991b3e12a",
    "tituloFirmante": "ING.",
    "nombre": "NOMBRE-TITULAR",
    "primerApellido": "APE-TITULAR",
    "segundoApellido": "SAPE-TITULAR",
    "puestoFirmante": "DIRECTOR GENERAL DE RESPONSABILIDADES Y SITUACIÓN PATRIMONIAL",
    "activo": 1,
    "fecharegistro": "2021-01-01T00:00:00.000"
}
```

---

## Registro del ente receptor

### Colección `enteReceptorDeclaracion` (base de datos: declaranet)

```json
{
    "_id": "XXXXXXX",
    "nombre": "Secretaría de la Función Pública",
    "fechaIncorporacion": "2019-10-08",
    "activo": true,
    "fechaDesincorporacion": "2019-10-05",
    "path": "VACIO",
    "datosContacto": {
        "nombreCompleto": "Nombre completo del contacto",
        "puesto": "Subdirector",
        "telefonoOficina": "numeroOfi",
        "telefonoCelular": "celular",
        "correoElectronico": "correo@ejemplo.gob.mx"
    },
    "llaveEncriptado": "864fd6ws7g",
    "fechaFirmaConvenio": "2019-10-05",
    "prefijo": "La",
    "ente": {
        "id": "5c892fec7eefe633e42cc985",
        "nombre": "Secretaría de la Función Pública",
        "nivelOrdenGobierno": {
            "nivelOrdenGobierno": "FEDERAL"
        },
        "ambitoPublico": "EJECUTIVO"
    },
    "collName": 100
}
```

---

## Registro del ente mediante GraphQL

El catálogo de entes se administra vía GraphQL en:
`http://${IP_HOST_DOCKER}:5001/graphiql/`

Para registrar un ente nuevo (ejemplo con `curl`):

```bash
curl -X POST \
  -H 'keyDoMutation:${KEY_API}' \
  -d '{"query":"mutation { agregarEnteNuevo(ente : { datosDeControl : { situacion : NORMAL usuarioActualiza : 0 } enteDesc : \"Secretaría de Salud de Tamaulipas\" identificadorINAI : 1 nivelGobierno : { nivelGobierno : ESTATAL entidadFederativa : { entidadFederativaDesc : \"AGUASCALIENTES\" idEntidadFederativa : 9 } } nombreCorto : \"SIGLAS\" rfc : \"\" poder : EJECUTIVO ramo : 12 segNac : NO_SEG_NAC tipoEntidad : SECRETARIA unidadResponsable : \"0\" }) { id enteDesc } }"}' \
  http://${IP_HOST_DOCKER}:5001/
```

Campos relevantes de la mutación:

| Campo | Descripción |
|-------|-------------|
| `enteDesc` | Nombre completo del ente (aparece en `enteReceptorDeclaracion`) |
| `identificadorINAI` | Identificador INAI |
| `nivelGobierno` | `FEDERAL`, `ESTATAL` o `MUNICIPAL` |
| `entidadFederativa.idEntidadFederativa` | ID del estado en `cat_entidad_federativa` |
| `nombreCorto` | Siglas del ente |
| `poder` | `EJECUTIVO`, `LEGISLATIVO`, `JUDICIAL` |
| `ramo` | Número de ramo |
| `tipoEntidad` | `SECRETARIA`, `ORGANO_AUTONOMO`, etc. |

---

## Consideraciones de seguridad

- Rotar **todas** las contraseñas y secretos antes de poner el sistema en producción.
- Las variables `LLAVE_PRIVADA` y `LLAVE_PUBLICA` deben ser un par RSA válido; sin ellas las operaciones JWT fallarán.
- Kong enruta los servicios internamente vía HTTP; usar TLS en el borde (Nginx Proxy Manager u otro reverse proxy).
- Nunca commitear `.env` ni archivos con credenciales.

---

## Consolidación de servicios (resumen técnico)

La arquitectura original contaba con ~82 contenedores y ~13 GB RAM. La versión actual corre en 21 contenedores con ~4–5 GB RAM:

| Antes | Después | Ahorro |
|-------|---------|--------|
| 31 microservicios de catálogo | 1 (`catalogosmain`) | ~3.7 GB RAM |
| 20 microservicios validadores | 1 (`validadoresmain`) | ~2.4 GB RAM |
| MongoDB 4.x en contenedor | MongoDB 7.0.30 externo | — |
| PostgreSQL 11 en contenedor | PostgreSQL 17.8 externo | — |
| Vert.x 3.x (drivers incompatibles) | **Vert.x 4.5.10** | corrección de conectividad |

---

## Notas: imágenes de login e institucional (base64)

Las imágenes del sistema se almacenan en MongoDB como base64 en el documento de `enteReceptorDeclaracion`:

- `imagenB64` — Imagen del login del sistema
- `imageninstitucionalB64` — Logo de la institución

Generador online: https://www.base64-image.de/

Los valores de ejemplo (imagen por defecto SFP) se encuentran en la versión anterior de este README o en el script de inicialización de la colección.




#!/usr/bin/env bash
# =============================================================================
# deploy.sh — Despliegue de DeclaraNet en CT 114 (declaranet-aquila)
#
# Infraestructura:
#   CT 114  — 10.0.0.114  AlmaLinux 9.4  Docker 29.2.1  8 GB RAM
#   MongoDB — 10.0.0.113:27017  (MongoDB 7.0.30, externo)
#   PgSQL   — 10.0.0.80:5432    (PostgreSQL 17.8, externo)
#   Ingreso — CT 103 (Nginx Proxy Manager) → 10.0.0.114:8000 (Kong)
#
# Uso:
#   ./deploy.sh                    # Primer despliegue completo
#   ./deploy.sh update <servicio>  # Actualizar un servicio
#   ./deploy.sh status             # Estado de contenedores + memoria
#   ./deploy.sh logs <servicio>    # Últimas 100 líneas de logs
#   ./deploy.sh stop               # Detener todos los servicios
#   ./deploy.sh rotate-keys        # Mostrar comandos de rotación de credenciales
# =============================================================================
set -euo pipefail

# ---------------------------------------------------------------------------
# Configuración
# ---------------------------------------------------------------------------
DEPLOY_DIR="/opt/declaranet"
COMPOSE_FILES="-f docker-compose.yml -f docker-compose-omext.yml -f docker-compose-oper-csp.yml"
ENV_FILE=".env"

# ---------------------------------------------------------------------------
# Colores
# ---------------------------------------------------------------------------
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
BLUE='\033[0;34m'
NC='\033[0m' # No Color

# ---------------------------------------------------------------------------
# Helpers
# ---------------------------------------------------------------------------
info()    { echo -e "${BLUE}[INFO]${NC}  $*"; }
ok()      { echo -e "${GREEN}[OK]${NC}    $*"; }
warn()    { echo -e "${YELLOW}[WARN]${NC}  $*"; }
error()   { echo -e "${RED}[ERROR]${NC} $*" >&2; exit 1; }
section() { echo -e "\n${YELLOW}=== $* ===${NC}"; }

# ---------------------------------------------------------------------------
# Pre-flight checks
# ---------------------------------------------------------------------------
preflight() {
    section "Pre-flight checks"

    # Directorio de trabajo
    if [[ ! -d "${DEPLOY_DIR}" ]]; then
        error "Directorio ${DEPLOY_DIR} no existe. Clona el repositorio primero."
    fi
    cd "${DEPLOY_DIR}"
    ok "Directorio: ${DEPLOY_DIR}"

    # .env
    if [[ ! -f "${ENV_FILE}" ]]; then
        error ".env no encontrado. Ejecuta: cp .env.example .env && nano .env"
    fi
    ok ".env presente"

    # Docker
    if ! command -v docker &>/dev/null; then
        error "Docker no está instalado"
    fi
    ok "Docker: $(docker version --format '{{.Server.Version}}' 2>/dev/null)"

    # Docker Compose
    if ! docker compose version &>/dev/null; then
        error "Docker Compose plugin no disponible"
    fi
    ok "Docker Compose: $(docker compose version --short 2>/dev/null)"

    # Conectividad MongoDB
    section "Verificando conectividad a bases de datos"
    if command -v nc &>/dev/null; then
        if nc -z -w3 10.0.0.113 27017 2>/dev/null; then
            ok "MongoDB 10.0.0.113:27017 — alcanzable"
        else
            warn "MongoDB 10.0.0.113:27017 — NO alcanzable (los servicios fallarán al iniciar)"
        fi
        if nc -z -w3 10.0.0.80 5432 2>/dev/null; then
            ok "PostgreSQL 10.0.0.80:5432 — alcanzable"
        else
            warn "PostgreSQL 10.0.0.80:5432 — NO alcanzable (los servicios fallarán al iniciar)"
        fi
    else
        warn "nc no disponible — omitiendo verificación de conectividad a BD"
    fi
}

# ---------------------------------------------------------------------------
# Primer despliegue
# ---------------------------------------------------------------------------
deploy_all() {
    preflight

    section "Construyendo imágenes"
    docker compose ${COMPOSE_FILES} build --parallel
    ok "Build completo"

    section "Levantando servicios"
    docker compose ${COMPOSE_FILES} up -d
    ok "Servicios iniciados"

    sleep 5
    show_status
}

# ---------------------------------------------------------------------------
# Actualizar un servicio
# ---------------------------------------------------------------------------
deploy_service() {
    local svc="${1:?Especifica el nombre del servicio}"
    preflight

    section "Actualizando servicio: ${svc}"
    docker compose ${COMPOSE_FILES} build "${svc}"
    docker compose ${COMPOSE_FILES} up -d --no-deps "${svc}"
    ok "Servicio ${svc} actualizado"

    echo ""
    docker compose ${COMPOSE_FILES} ps "${svc}"
}

# ---------------------------------------------------------------------------
# Estado + memoria
# ---------------------------------------------------------------------------
show_status() {
    section "Estado de contenedores"
    docker compose ${COMPOSE_FILES} ps --format "table {{.Name}}\t{{.Status}}\t{{.Ports}}" 2>/dev/null \
        || docker compose ${COMPOSE_FILES} ps

    section "Uso de memoria"
    docker stats --no-stream \
        --format "table {{.Name}}\t{{.MemUsage}}\t{{.MemPerc}}\t{{.CPUPerc}}"

    section "Resumen de memoria total"
    local total_used
    total_used=$(docker stats --no-stream --format "{{.MemUsage}}" \
        | awk -F'/' '{
            val=$1; unit=substr(val, length(val)-1);
            num=val+0;
            if (unit=="GiB") sum+=num*1024;
            else if (unit=="MiB") sum+=num;
            else if (unit=="KiB") sum+=num/1024;
        } END { printf "%.0f MiB\n", sum }')
    echo "Total estimado en uso: ${total_used}"
}

# ---------------------------------------------------------------------------
# Logs
# ---------------------------------------------------------------------------
show_logs() {
    local svc="${1:?Especifica el nombre del servicio}"
    cd "${DEPLOY_DIR}"
    docker compose ${COMPOSE_FILES} logs -f --tail=100 "${svc}"
}

# ---------------------------------------------------------------------------
# Detener servicios
# ---------------------------------------------------------------------------
stop_all() {
    cd "${DEPLOY_DIR}"
    section "Deteniendo todos los servicios"
    docker compose ${COMPOSE_FILES} down
    ok "Todos los servicios detenidos"
}

# ---------------------------------------------------------------------------
# Rotación de credenciales (modo informativo)
# ---------------------------------------------------------------------------
rotate_keys() {
    section "Comandos para rotación de credenciales (Phase 4)"
    cat <<'EOF'

# ── Generar contraseñas aleatorias ────────────────────────────────────────
openssl rand -base64 32    # Para MongoDB + PostgreSQL passwords
openssl rand -hex 32       # Para KEY_API, SECRET_KEY, OPER_SECRET_KEY, OMEXT_SECRET_KEY

# ── Par RSA para LLAVE_PRIVADA / LLAVE_PUBLICA ────────────────────────────
openssl genpkey -algorithm RSA -pkeyopt rsa_keygen_bits:2048 -out private.pem
openssl rsa -pubout -in private.pem -out public.pem

# Extraer PKCS8 base64 (LLAVE_PRIVADA en .env):
openssl pkcs8 -topk8 -inform PEM -outform DER -in private.pem -nocrypt | base64 -w 0

# Extraer DER base64 (LLAVE_PUBLICA en .env):
openssl rsa -pubout -outform DER -in private.pem | base64 -w 0

# ── Lista de credenciales a rotar ─────────────────────────────────────────
# [ ] MongoDB passwords (3 instancias)
# [ ] PostgreSQL passwords (2 instancias)
# [ ] KEY_API
# [ ] SECRET_KEY
# [ ] OPER_SECRET_KEY
# [ ] OMEXT_SECRET_KEY
# [ ] LLAVE_PRIVADA / LLAVE_PUBLICA (par RSA)

EOF
}

# ---------------------------------------------------------------------------
# Git pull + redeploy (actualización desde repositorio)
# ---------------------------------------------------------------------------
pull_and_deploy() {
    preflight

    section "Bajando cambios del repositorio"
    git -C "${DEPLOY_DIR}" pull --ff-only
    ok "Git pull completo"

    section "Reconstruyendo y reiniciando servicios modificados"
    docker compose ${COMPOSE_FILES} build --parallel
    docker compose ${COMPOSE_FILES} up -d
    ok "Servicios actualizados"

    sleep 5
    show_status
}

# ---------------------------------------------------------------------------
# Ayuda
# ---------------------------------------------------------------------------
usage() {
    cat <<EOF

${YELLOW}DeclaraNet — Script de despliegue${NC}
CT 114 (declaranet-aquila) — 10.0.0.114

Uso:
  $(basename "$0")                    Primer despliegue completo (build + up)
  $(basename "$0") update <servicio>  Reconstruir y reiniciar un servicio
  $(basename "$0") pull               git pull + rebuild + up -d
  $(basename "$0") status             Estado de contenedores y uso de memoria
  $(basename "$0") logs <servicio>    Ver logs en tiempo real
  $(basename "$0") stop               Detener todos los servicios (docker compose down)
  $(basename "$0") rotate-keys        Mostrar comandos de rotación de credenciales

Servicios principales (docker-compose.yml):
  kong-api-gateway, catalogosmain, validadoresmain,
  ip-back, ip-registro-back, ip-front, dnet-front,
  consultadeclaracion, guardadeclaracion, iniciodeclaracion,
  entereceptordecla, recepcionfirma, servicioimpresion,
  mailsendersfp, cmailsendersfp, cumplimiento,
  dependencias, tokens, validaciondeclaracion

Servicios omext (docker-compose-omext.yml):
  omextreportes, omextservicioimpresion, omextback, omextfront

Servicios oper/csp (docker-compose-oper-csp.yml):
  operback, operfront, consultapublica, servidorespublicosfront

EOF
}

# ---------------------------------------------------------------------------
# Main
# ---------------------------------------------------------------------------
case "${1:-}" in
    ""|all)
        deploy_all
        ;;
    update)
        deploy_service "${2:-}"
        ;;
    pull)
        pull_and_deploy
        ;;
    status)
        cd "${DEPLOY_DIR}"
        show_status
        ;;
    logs)
        show_logs "${2:-}"
        ;;
    stop)
        stop_all
        ;;
    rotate-keys)
        rotate_keys
        ;;
    help|--help|-h)
        usage
        ;;
    *)
        error "Comando desconocido: '${1}'. Usa './deploy.sh help' para ver opciones."
        ;;
esac

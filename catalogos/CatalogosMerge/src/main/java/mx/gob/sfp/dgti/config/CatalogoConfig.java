/**
 * @(#)CatalogoConfig.java  Phase 1 — Catalog Consolidation
 *
 * Mapeo tabla PostgreSQL → puerto HTTP para los 30 catálogos DeclaraNet.
 * El servicio CatalogosMerge despliega 30 instancias de Server.java en un
 * solo JVM, cada una escuchando en su puerto asignado.
 *
 * Rango de puertos: 8101 (CatAdeudo) — 8130 (CatVehiculo)
 */
package mx.gob.sfp.dgti.config;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * Configuración estática de catálogos: nombre de tabla y puerto asignado.
 *
 * @author Phase-1 consolidation
 */
public final class CatalogoConfig {

    private CatalogoConfig() { }

    /**
     * Entrada inmutable que asocia una tabla PostgreSQL a un puerto HTTP.
     */
    public static final class CatEntry {
        private final String tabla;
        private final int puerto;

        public CatEntry(String tabla, int puerto) {
            this.tabla = tabla;
            this.puerto = puerto;
        }

        public String getTabla()  { return tabla;  }
        public int    getPuerto() { return puerto; }

        @Override
        public String toString() {
            return tabla + "@" + puerto;
        }
    }

    /**
     * Lista ordenada de los 30 catálogos.
     * Orden: alfabético por directorio de servicio original.
     * Puertos asignados: 8101 – 8130.
     */
    public static final List<CatEntry> CATALOGOS = Collections.unmodifiableList(Arrays.asList(
        new CatEntry("cat_tipo_adeudo",              8101),  // CatAdeudo
        new CatEntry("cat_ambito_sector",            8102),  // CatAmbitoSec
        new CatEntry("cat_beneficiario_programa",    8103),  // CatBeneficiarioPro
        new CatEntry("cat_tipo_beneficio",           8104),  // CatBeneficio
        new CatEntry("cat_codigo_postal",            8105),  // CatCodigoPostal
        new CatEntry("cat_entidad_federativa",       8106),  // CatEntidadFed
        new CatEntry("cat_estado_civil",             8107),  // CatEstadoCivil
        new CatEntry("cat_forma_adquisicion_bien",   8108),  // CatFormaAdqBien
        new CatEntry("cat_tipo_bien_inmueble",       8109),  // CatInmueble
        new CatEntry("cat_tipo_institucion",         8110),  // CatInstitucion
        new CatEntry("cat_tipo_instrumento",         8111),  // CatInstrumento
        new CatEntry("cat_tipo_inversion",           8112),  // CatInversion
        new CatEntry("cat_moneda",                   8113),  // CatMoneda
        new CatEntry("cat_motivo_baja_bien",         8114),  // CatMotivoBajaB
        new CatEntry("cat_tipo_bien_mueble",         8115),  // CatMueble
        new CatEntry("cat_municipio_alcaldia",       8116),  // CatMunicipioA
        new CatEntry("cat_nacionalidad",             8117),  // CatNacionalidad
        new CatEntry("cat_nivel_academico",          8118),  // CatNivelAcad
        new CatEntry("cat_nivel_jerarquico",         8119),  // CatNivelJerarq
        new CatEntry("cat_pais",                     8120),  // CatPais
        new CatEntry("cat_regimen_matrimonial",      8121),  // CatRegimenMat
        new CatEntry("cat_tipo_relacion_bienes",     8122),  // CatRelBienes
        new CatEntry("cat_tipo_relacion_dependientes", 8123),// CatRelDependiente
        new CatEntry("cat_sector_privado",           8124),  // CatSectorPriv
        new CatEntry("cat_subtipo_inversion",        8125),  // CatSubInversion
        new CatEntry("cat_tipo_apoyo",               8126),  // CatTipoApoyo
        new CatEntry("cat_tipo_declaracion",         8127),  // CatTipoDecla
        new CatEntry("cat_tipo_participacion",       8128),  // CatTipoParticip
        new CatEntry("cat_titular",                  8129),  // CatTitular
        new CatEntry("cat_tipo_vehiculo",            8130)   // CatVehiculo
    ));
}

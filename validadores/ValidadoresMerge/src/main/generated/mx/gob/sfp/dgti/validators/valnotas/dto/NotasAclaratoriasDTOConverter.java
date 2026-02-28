package mx.gob.sfp.dgti.validators.valnotas.dto;

import io.vertx.core.json.JsonObject;
import io.vertx.core.json.JsonArray;
import java.time.Instant;
import java.time.format.DateTimeFormatter;

/**
 * Converter for {@link mx.gob.sfp.dgti.validators.valnotas.dto.NotasAclaratoriasDTO}.
 * NOTE: This class has been automatically generated from the {@link mx.gob.sfp.dgti.validators.valnotas.dto.NotasAclaratoriasDTO} original class using Vert.x codegen.
 */
public class NotasAclaratoriasDTOConverter {

  public static void fromJson(Iterable<java.util.Map.Entry<String, Object>> json, NotasAclaratoriasDTO obj) {
    for (java.util.Map.Entry<String, Object> member : json) {
      switch (member.getKey()) {
        case "actividadAnualAnterior":
          if (member.getValue() instanceof JsonObject) {
            obj.setActividadAnualAnterior(new mx.gob.sfp.dgti.validators.valnotas.dto.NotaDTO((JsonObject)member.getValue()));
          }
          break;
        case "adeudosPasivos":
          if (member.getValue() instanceof JsonObject) {
            obj.setAdeudosPasivos(new mx.gob.sfp.dgti.validators.valnotas.dto.NotaDTO((JsonObject)member.getValue()));
          }
          break;
        case "apoyos":
          if (member.getValue() instanceof JsonObject) {
            obj.setApoyos(new mx.gob.sfp.dgti.validators.valnotas.dto.NotaDTO((JsonObject)member.getValue()));
          }
          break;
        case "beneficiosPrivados":
          if (member.getValue() instanceof JsonObject) {
            obj.setBeneficiosPrivados(new mx.gob.sfp.dgti.validators.valnotas.dto.NotaDTO((JsonObject)member.getValue()));
          }
          break;
        case "bienesInmuebles":
          if (member.getValue() instanceof JsonObject) {
            obj.setBienesInmuebles(new mx.gob.sfp.dgti.validators.valnotas.dto.NotaDTO((JsonObject)member.getValue()));
          }
          break;
        case "bienesMuebles":
          if (member.getValue() instanceof JsonObject) {
            obj.setBienesMuebles(new mx.gob.sfp.dgti.validators.valnotas.dto.NotaDTO((JsonObject)member.getValue()));
          }
          break;
        case "clientesPrincipales":
          if (member.getValue() instanceof JsonObject) {
            obj.setClientesPrincipales(new mx.gob.sfp.dgti.validators.valnotas.dto.NotaDTO((JsonObject)member.getValue()));
          }
          break;
        case "datosCurricularesDeclarante":
          if (member.getValue() instanceof JsonObject) {
            obj.setDatosCurricularesDeclarante(new mx.gob.sfp.dgti.validators.valnotas.dto.NotaDTO((JsonObject)member.getValue()));
          }
          break;
        case "datosDependientesEconomicos":
          if (member.getValue() instanceof JsonObject) {
            obj.setDatosDependientesEconomicos(new mx.gob.sfp.dgti.validators.valnotas.dto.NotaDTO((JsonObject)member.getValue()));
          }
          break;
        case "datosEmpleoCargoComision":
          if (member.getValue() instanceof JsonObject) {
            obj.setDatosEmpleoCargoComision(new mx.gob.sfp.dgti.validators.valnotas.dto.NotaDTO((JsonObject)member.getValue()));
          }
          break;
        case "datosGenerales":
          if (member.getValue() instanceof JsonObject) {
            obj.setDatosGenerales(new mx.gob.sfp.dgti.validators.valnotas.dto.NotaDTO((JsonObject)member.getValue()));
          }
          break;
        case "datosParejas":
          if (member.getValue() instanceof JsonObject) {
            obj.setDatosParejas(new mx.gob.sfp.dgti.validators.valnotas.dto.NotaDTO((JsonObject)member.getValue()));
          }
          break;
        case "detalleAvisoCambioDependencia":
          if (member.getValue() instanceof JsonObject) {
            obj.setDetalleAvisoCambioDependencia(new mx.gob.sfp.dgti.validators.valnotas.dto.NotaDTO((JsonObject)member.getValue()));
          }
          break;
        case "domicilioDeclarante":
          if (member.getValue() instanceof JsonObject) {
            obj.setDomicilioDeclarante(new mx.gob.sfp.dgti.validators.valnotas.dto.NotaDTO((JsonObject)member.getValue()));
          }
          break;
        case "experienciasLaborales":
          if (member.getValue() instanceof JsonObject) {
            obj.setExperienciasLaborales(new mx.gob.sfp.dgti.validators.valnotas.dto.NotaDTO((JsonObject)member.getValue()));
          }
          break;
        case "fideicomisos":
          if (member.getValue() instanceof JsonObject) {
            obj.setFideicomisos(new mx.gob.sfp.dgti.validators.valnotas.dto.NotaDTO((JsonObject)member.getValue()));
          }
          break;
        case "ingresos":
          if (member.getValue() instanceof JsonObject) {
            obj.setIngresos(new mx.gob.sfp.dgti.validators.valnotas.dto.NotaDTO((JsonObject)member.getValue()));
          }
          break;
        case "inversionesCuentasValores":
          if (member.getValue() instanceof JsonObject) {
            obj.setInversionesCuentasValores(new mx.gob.sfp.dgti.validators.valnotas.dto.NotaDTO((JsonObject)member.getValue()));
          }
          break;
        case "participaEmpresasSociedadesAsociaciones":
          if (member.getValue() instanceof JsonObject) {
            obj.setParticipaEmpresasSociedadesAsociaciones(new mx.gob.sfp.dgti.validators.valnotas.dto.NotaDTO((JsonObject)member.getValue()));
          }
          break;
        case "participacionTomaDecisiones":
          if (member.getValue() instanceof JsonObject) {
            obj.setParticipacionTomaDecisiones(new mx.gob.sfp.dgti.validators.valnotas.dto.NotaDTO((JsonObject)member.getValue()));
          }
          break;
        case "prestamoComodato":
          if (member.getValue() instanceof JsonObject) {
            obj.setPrestamoComodato(new mx.gob.sfp.dgti.validators.valnotas.dto.NotaDTO((JsonObject)member.getValue()));
          }
          break;
        case "representaciones":
          if (member.getValue() instanceof JsonObject) {
            obj.setRepresentaciones(new mx.gob.sfp.dgti.validators.valnotas.dto.NotaDTO((JsonObject)member.getValue()));
          }
          break;
        case "vehiculos":
          if (member.getValue() instanceof JsonObject) {
            obj.setVehiculos(new mx.gob.sfp.dgti.validators.valnotas.dto.NotaDTO((JsonObject)member.getValue()));
          }
          break;
      }
    }
  }

  public static void toJson(NotasAclaratoriasDTO obj, JsonObject json) {
    toJson(obj, json.getMap());
  }

  public static void toJson(NotasAclaratoriasDTO obj, java.util.Map<String, Object> json) {
    if (obj.getActividadAnualAnterior() != null) {
      json.put("actividadAnualAnterior", obj.getActividadAnualAnterior().toJson());
    }
    if (obj.getAdeudosPasivos() != null) {
      json.put("adeudosPasivos", obj.getAdeudosPasivos().toJson());
    }
    if (obj.getApoyos() != null) {
      json.put("apoyos", obj.getApoyos().toJson());
    }
    if (obj.getBeneficiosPrivados() != null) {
      json.put("beneficiosPrivados", obj.getBeneficiosPrivados().toJson());
    }
    if (obj.getBienesInmuebles() != null) {
      json.put("bienesInmuebles", obj.getBienesInmuebles().toJson());
    }
    if (obj.getBienesMuebles() != null) {
      json.put("bienesMuebles", obj.getBienesMuebles().toJson());
    }
    if (obj.getClientesPrincipales() != null) {
      json.put("clientesPrincipales", obj.getClientesPrincipales().toJson());
    }
    if (obj.getDatosCurricularesDeclarante() != null) {
      json.put("datosCurricularesDeclarante", obj.getDatosCurricularesDeclarante().toJson());
    }
    if (obj.getDatosDependientesEconomicos() != null) {
      json.put("datosDependientesEconomicos", obj.getDatosDependientesEconomicos().toJson());
    }
    if (obj.getDatosEmpleoCargoComision() != null) {
      json.put("datosEmpleoCargoComision", obj.getDatosEmpleoCargoComision().toJson());
    }
    if (obj.getDatosGenerales() != null) {
      json.put("datosGenerales", obj.getDatosGenerales().toJson());
    }
    if (obj.getDatosParejas() != null) {
      json.put("datosParejas", obj.getDatosParejas().toJson());
    }
    if (obj.getDetalleAvisoCambioDependencia() != null) {
      json.put("detalleAvisoCambioDependencia", obj.getDetalleAvisoCambioDependencia().toJson());
    }
    if (obj.getDomicilioDeclarante() != null) {
      json.put("domicilioDeclarante", obj.getDomicilioDeclarante().toJson());
    }
    if (obj.getExperienciasLaborales() != null) {
      json.put("experienciasLaborales", obj.getExperienciasLaborales().toJson());
    }
    if (obj.getFideicomisos() != null) {
      json.put("fideicomisos", obj.getFideicomisos().toJson());
    }
    if (obj.getIngresos() != null) {
      json.put("ingresos", obj.getIngresos().toJson());
    }
    if (obj.getInversionesCuentasValores() != null) {
      json.put("inversionesCuentasValores", obj.getInversionesCuentasValores().toJson());
    }
    if (obj.getParticipaEmpresasSociedadesAsociaciones() != null) {
      json.put("participaEmpresasSociedadesAsociaciones", obj.getParticipaEmpresasSociedadesAsociaciones().toJson());
    }
    if (obj.getParticipacionTomaDecisiones() != null) {
      json.put("participacionTomaDecisiones", obj.getParticipacionTomaDecisiones().toJson());
    }
    if (obj.getPrestamoComodato() != null) {
      json.put("prestamoComodato", obj.getPrestamoComodato().toJson());
    }
    if (obj.getRepresentaciones() != null) {
      json.put("representaciones", obj.getRepresentaciones().toJson());
    }
    if (obj.getVehiculos() != null) {
      json.put("vehiculos", obj.getVehiculos().toJson());
    }
  }
}

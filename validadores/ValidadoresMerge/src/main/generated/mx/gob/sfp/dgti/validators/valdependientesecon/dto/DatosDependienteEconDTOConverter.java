package mx.gob.sfp.dgti.validators.valdependientesecon.dto;

import io.vertx.core.json.JsonObject;
import io.vertx.core.json.JsonArray;
import java.time.Instant;
import java.time.format.DateTimeFormatter;

/**
 * Converter for {@link mx.gob.sfp.dgti.validators.valdependientesecon.dto.DatosDependienteEconDTO}.
 * NOTE: This class has been automatically generated from the {@link mx.gob.sfp.dgti.validators.valdependientesecon.dto.DatosDependienteEconDTO} original class using Vert.x codegen.
 */
public class DatosDependienteEconDTOConverter {

  public static void fromJson(Iterable<java.util.Map.Entry<String, Object>> json, DatosDependienteEconDTO obj) {
    for (java.util.Map.Entry<String, Object> member : json) {
      switch (member.getKey()) {
        case "actividadLaboral":
          if (member.getValue() instanceof JsonObject) {
            obj.setActividadLaboral(new mx.gob.sfp.dgti.declaracion.dto.general.ActividadLaboralNoDeclDTO((JsonObject)member.getValue()));
          }
          break;
        case "ciudadanoExtranjero":
          if (member.getValue() instanceof JsonObject) {
            obj.setCiudadanoExtranjero(new mx.gob.sfp.dgti.validators.valdependientesecon.dto.CiudadanoExtranjeroDTO((JsonObject)member.getValue()));
          }
          break;
        case "datosPersonales":
          if (member.getValue() instanceof JsonObject) {
            obj.setDatosPersonales(new mx.gob.sfp.dgti.declaracion.dto.general.DatosPersonalesNoDeclDTO((JsonObject)member.getValue()));
          }
          break;
        case "domicilioDependienteEconomico":
          if (member.getValue() instanceof JsonObject) {
            obj.setDomicilioDependienteEconomico(new mx.gob.sfp.dgti.validators.valdependientesecon.dto.DomicilioDepEconDTO((JsonObject)member.getValue()));
          }
          break;
        case "habitaDomicilioDeclarante":
          if (member.getValue() instanceof Boolean) {
            obj.setHabitaDomicilioDeclarante((Boolean)member.getValue());
          }
          break;
        case "id":
          if (member.getValue() instanceof String) {
            obj.setId((String)member.getValue());
          }
          break;
        case "idPosicionVista":
          if (member.getValue() instanceof String) {
            obj.setIdPosicionVista((String)member.getValue());
          }
          break;
        case "ninguno":
          if (member.getValue() instanceof Boolean) {
            obj.setNinguno((Boolean)member.getValue());
          }
          break;
        case "parentescoRelacion":
          if (member.getValue() instanceof JsonObject) {
            obj.setParentescoRelacion(new mx.gob.sfp.dgti.declaracion.dto.individual.CatalogoDTO((JsonObject)member.getValue()));
          }
          break;
        case "parentescoRelacionOtro":
          if (member.getValue() instanceof String) {
            obj.setParentescoRelacionOtro((String)member.getValue());
          }
          break;
        case "registroHistorico":
          if (member.getValue() instanceof Boolean) {
            obj.setRegistroHistorico((Boolean)member.getValue());
          }
          break;
        case "tipoOperacion":
          if (member.getValue() instanceof String) {
            obj.setTipoOperacion(mx.gob.sfp.dgti.declaracion.enums.catalogos.EnumTipoOperacion.valueOf((String)member.getValue()));
          }
          break;
        case "verificar":
          if (member.getValue() instanceof Boolean) {
            obj.setVerificar((Boolean)member.getValue());
          }
          break;
      }
    }
  }

  public static void toJson(DatosDependienteEconDTO obj, JsonObject json) {
    toJson(obj, json.getMap());
  }

  public static void toJson(DatosDependienteEconDTO obj, java.util.Map<String, Object> json) {
    if (obj.getActividadLaboral() != null) {
      json.put("actividadLaboral", obj.getActividadLaboral().toJson());
    }
    if (obj.getCiudadanoExtranjero() != null) {
      json.put("ciudadanoExtranjero", obj.getCiudadanoExtranjero().toJson());
    }
    if (obj.getDatosPersonales() != null) {
      json.put("datosPersonales", obj.getDatosPersonales().toJson());
    }
    if (obj.getDomicilioDependienteEconomico() != null) {
      json.put("domicilioDependienteEconomico", obj.getDomicilioDependienteEconomico().toJson());
    }
    if (obj.getHabitaDomicilioDeclarante() != null) {
      json.put("habitaDomicilioDeclarante", obj.getHabitaDomicilioDeclarante());
    }
    if (obj.getId() != null) {
      json.put("id", obj.getId());
    }
    if (obj.getIdPosicionVista() != null) {
      json.put("idPosicionVista", obj.getIdPosicionVista());
    }
    json.put("ninguno", obj.isNinguno());
    if (obj.getParentescoRelacion() != null) {
      json.put("parentescoRelacion", obj.getParentescoRelacion().toJson());
    }
    if (obj.getParentescoRelacionOtro() != null) {
      json.put("parentescoRelacionOtro", obj.getParentescoRelacionOtro());
    }
    json.put("registroHistorico", obj.isRegistroHistorico());
    if (obj.getTipoOperacion() != null) {
      json.put("tipoOperacion", obj.getTipoOperacion().name());
    }
    json.put("verificar", obj.isVerificar());
  }
}

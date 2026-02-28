package mx.gob.sfp.dgti.validators.valdatospareja.dto;

import io.vertx.core.json.JsonObject;
import io.vertx.core.json.JsonArray;
import java.time.Instant;
import java.time.format.DateTimeFormatter;

/**
 * Converter for {@link mx.gob.sfp.dgti.validators.valdatospareja.dto.DatosParejaDTO}.
 * NOTE: This class has been automatically generated from the {@link mx.gob.sfp.dgti.validators.valdatospareja.dto.DatosParejaDTO} original class using Vert.x codegen.
 */
public class DatosParejaDTOConverter {

  public static void fromJson(Iterable<java.util.Map.Entry<String, Object>> json, DatosParejaDTO obj) {
    for (java.util.Map.Entry<String, Object> member : json) {
      switch (member.getKey()) {
        case "actividadLaboral":
          if (member.getValue() instanceof JsonObject) {
            obj.setActividadLaboral(new mx.gob.sfp.dgti.declaracion.dto.general.ActividadLaboralNoDeclDTO((JsonObject)member.getValue()));
          }
          break;
        case "ciudadanoExtranjero":
          if (member.getValue() instanceof JsonObject) {
            obj.setCiudadanoExtranjero(new mx.gob.sfp.dgti.validators.valdatospareja.dto.CiudadanoExtranjeroDTO((JsonObject)member.getValue()));
          }
          break;
        case "datosPersonales":
          if (member.getValue() instanceof JsonObject) {
            obj.setDatosPersonales(new mx.gob.sfp.dgti.declaracion.dto.general.DatosPersonalesNoDeclDTO((JsonObject)member.getValue()));
          }
          break;
        case "domicilioDependienteEconomico":
          if (member.getValue() instanceof JsonObject) {
            obj.setDomicilioDependienteEconomico(new mx.gob.sfp.dgti.validators.valdatospareja.dto.DomicilioDepEconDTO((JsonObject)member.getValue()));
          }
          break;
        case "esDependienteEconomico":
          if (member.getValue() instanceof Boolean) {
            obj.setEsDependienteEconomico((Boolean)member.getValue());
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
        case "registroHistorico":
          if (member.getValue() instanceof Boolean) {
            obj.setRegistroHistorico((Boolean)member.getValue());
          }
          break;
        case "relacionConDeclarante":
          if (member.getValue() instanceof String) {
            obj.setRelacionConDeclarante(mx.gob.sfp.dgti.declaracion.enums.catalogos.EnumRelacionDeclarante.valueOf((String)member.getValue()));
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

  public static void toJson(DatosParejaDTO obj, JsonObject json) {
    toJson(obj, json.getMap());
  }

  public static void toJson(DatosParejaDTO obj, java.util.Map<String, Object> json) {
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
    json.put("esDependienteEconomico", obj.isEsDependienteEconomico());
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
    json.put("registroHistorico", obj.isRegistroHistorico());
    if (obj.getRelacionConDeclarante() != null) {
      json.put("relacionConDeclarante", obj.getRelacionConDeclarante().name());
    }
    if (obj.getTipoOperacion() != null) {
      json.put("tipoOperacion", obj.getTipoOperacion().name());
    }
    json.put("verificar", obj.isVerificar());
  }
}

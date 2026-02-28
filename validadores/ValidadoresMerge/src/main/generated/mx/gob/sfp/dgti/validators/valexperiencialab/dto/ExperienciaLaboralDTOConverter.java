package mx.gob.sfp.dgti.validators.valexperiencialab.dto;

import io.vertx.core.json.JsonObject;
import io.vertx.core.json.JsonArray;
import java.time.Instant;
import java.time.format.DateTimeFormatter;

/**
 * Converter for {@link mx.gob.sfp.dgti.validators.valexperiencialab.dto.ExperienciaLaboralDTO}.
 * NOTE: This class has been automatically generated from the {@link mx.gob.sfp.dgti.validators.valexperiencialab.dto.ExperienciaLaboralDTO} original class using Vert.x codegen.
 */
public class ExperienciaLaboralDTOConverter {

  public static void fromJson(Iterable<java.util.Map.Entry<String, Object>> json, ExperienciaLaboralDTO obj) {
    for (java.util.Map.Entry<String, Object> member : json) {
      switch (member.getKey()) {
        case "actividadLaboral":
          if (member.getValue() instanceof JsonObject) {
            obj.setActividadLaboral(new mx.gob.sfp.dgti.declaracion.dto.general.ActividadLaboralDTO((JsonObject)member.getValue()));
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

  public static void toJson(ExperienciaLaboralDTO obj, JsonObject json) {
    toJson(obj, json.getMap());
  }

  public static void toJson(ExperienciaLaboralDTO obj, java.util.Map<String, Object> json) {
    if (obj.getActividadLaboral() != null) {
      json.put("actividadLaboral", obj.getActividadLaboral().toJson());
    }
    if (obj.getId() != null) {
      json.put("id", obj.getId());
    }
    if (obj.getIdPosicionVista() != null) {
      json.put("idPosicionVista", obj.getIdPosicionVista());
    }
    json.put("registroHistorico", obj.isRegistroHistorico());
    if (obj.getTipoOperacion() != null) {
      json.put("tipoOperacion", obj.getTipoOperacion().name());
    }
    json.put("verificar", obj.isVerificar());
  }
}

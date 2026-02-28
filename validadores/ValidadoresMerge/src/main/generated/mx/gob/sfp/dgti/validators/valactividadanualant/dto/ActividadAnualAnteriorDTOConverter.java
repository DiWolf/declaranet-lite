package mx.gob.sfp.dgti.validators.valactividadanualant.dto;

import io.vertx.core.json.JsonObject;
import io.vertx.core.json.JsonArray;
import java.time.Instant;
import java.time.format.DateTimeFormatter;

/**
 * Converter for {@link mx.gob.sfp.dgti.validators.valactividadanualant.dto.ActividadAnualAnteriorDTO}.
 * NOTE: This class has been automatically generated from the {@link mx.gob.sfp.dgti.validators.valactividadanualant.dto.ActividadAnualAnteriorDTO} original class using Vert.x codegen.
 */
public class ActividadAnualAnteriorDTOConverter {

  public static void fromJson(Iterable<java.util.Map.Entry<String, Object>> json, ActividadAnualAnteriorDTO obj) {
    for (java.util.Map.Entry<String, Object> member : json) {
      switch (member.getKey()) {
        case "aclaracionesObservaciones":
          if (member.getValue() instanceof String) {
            obj.setAclaracionesObservaciones((String)member.getValue());
          }
          break;
        case "actividadAnual":
          if (member.getValue() instanceof JsonObject) {
            obj.setActividadAnual(new mx.gob.sfp.dgti.declaracion.dto.general.ActividadAnualDTO((JsonObject)member.getValue()));
          }
          break;
        case "encabezado":
          if (member.getValue() instanceof JsonObject) {
            obj.setEncabezado(new mx.gob.sfp.dgti.declaracion.dto.base.EncabezadoDTO((JsonObject)member.getValue()));
          }
          break;
        case "servidorPublicoAnioAnterior":
          if (member.getValue() instanceof Boolean) {
            obj.setServidorPublicoAnioAnterior((Boolean)member.getValue());
          }
          break;
      }
    }
  }

  public static void toJson(ActividadAnualAnteriorDTO obj, JsonObject json) {
    toJson(obj, json.getMap());
  }

  public static void toJson(ActividadAnualAnteriorDTO obj, java.util.Map<String, Object> json) {
    if (obj.getAclaracionesObservaciones() != null) {
      json.put("aclaracionesObservaciones", obj.getAclaracionesObservaciones());
    }
    if (obj.getActividadAnual() != null) {
      json.put("actividadAnual", obj.getActividadAnual().toJson());
    }
    if (obj.getEncabezado() != null) {
      json.put("encabezado", obj.getEncabezado().toJson());
    }
    json.put("servidorPublicoAnioAnterior", obj.isServidorPublicoAnioAnterior());
  }
}

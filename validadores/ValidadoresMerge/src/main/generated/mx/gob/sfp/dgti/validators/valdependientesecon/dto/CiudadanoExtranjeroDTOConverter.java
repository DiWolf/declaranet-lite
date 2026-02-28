package mx.gob.sfp.dgti.validators.valdependientesecon.dto;

import io.vertx.core.json.JsonObject;
import io.vertx.core.json.JsonArray;
import java.time.Instant;
import java.time.format.DateTimeFormatter;

/**
 * Converter for {@link mx.gob.sfp.dgti.validators.valdependientesecon.dto.CiudadanoExtranjeroDTO}.
 * NOTE: This class has been automatically generated from the {@link mx.gob.sfp.dgti.validators.valdependientesecon.dto.CiudadanoExtranjeroDTO} original class using Vert.x codegen.
 */
public class CiudadanoExtranjeroDTOConverter {

  public static void fromJson(Iterable<java.util.Map.Entry<String, Object>> json, CiudadanoExtranjeroDTO obj) {
    for (java.util.Map.Entry<String, Object> member : json) {
      switch (member.getKey()) {
        case "curp":
          if (member.getValue() instanceof String) {
            obj.setCurp((String)member.getValue());
          }
          break;
        case "esExtranjero":
          if (member.getValue() instanceof Boolean) {
            obj.setEsExtranjero((Boolean)member.getValue());
          }
          break;
      }
    }
  }

  public static void toJson(CiudadanoExtranjeroDTO obj, JsonObject json) {
    toJson(obj, json.getMap());
  }

  public static void toJson(CiudadanoExtranjeroDTO obj, java.util.Map<String, Object> json) {
    if (obj.getCurp() != null) {
      json.put("curp", obj.getCurp());
    }
    if (obj.getEsExtranjero() != null) {
      json.put("esExtranjero", obj.getEsExtranjero());
    }
  }
}

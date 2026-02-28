package mx.gob.sfp.dgti.validators.valnotas.dto;

import io.vertx.core.json.JsonObject;
import io.vertx.core.json.JsonArray;
import java.time.Instant;
import java.time.format.DateTimeFormatter;

/**
 * Converter for {@link mx.gob.sfp.dgti.validators.valnotas.dto.NotaDTO}.
 * NOTE: This class has been automatically generated from the {@link mx.gob.sfp.dgti.validators.valnotas.dto.NotaDTO} original class using Vert.x codegen.
 */
public class NotaDTOConverter {

  public static void fromJson(Iterable<java.util.Map.Entry<String, Object>> json, NotaDTO obj) {
    for (java.util.Map.Entry<String, Object> member : json) {
      switch (member.getKey()) {
        case "aclaracionesObservaciones":
          if (member.getValue() instanceof String) {
            obj.setAclaracionesObservaciones((String)member.getValue());
          }
          break;
      }
    }
  }

  public static void toJson(NotaDTO obj, JsonObject json) {
    toJson(obj, json.getMap());
  }

  public static void toJson(NotaDTO obj, java.util.Map<String, Object> json) {
    if (obj.getAclaracionesObservaciones() != null) {
      json.put("aclaracionesObservaciones", obj.getAclaracionesObservaciones());
    }
  }
}

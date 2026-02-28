package mx.gob.sfp.dgti.validators.valdatoscurriculares.dto;

import io.vertx.core.json.JsonObject;
import io.vertx.core.json.JsonArray;
import java.time.Instant;
import java.time.format.DateTimeFormatter;

/**
 * Converter for {@link mx.gob.sfp.dgti.validators.valdatoscurriculares.dto.DocumentoObtenidoDTO}.
 * NOTE: This class has been automatically generated from the {@link mx.gob.sfp.dgti.validators.valdatoscurriculares.dto.DocumentoObtenidoDTO} original class using Vert.x codegen.
 */
public class DocumentoObtenidoDTOConverter {

  public static void fromJson(Iterable<java.util.Map.Entry<String, Object>> json, DocumentoObtenidoDTO obj) {
    for (java.util.Map.Entry<String, Object> member : json) {
      switch (member.getKey()) {
        case "fechaObtencion":
          if (member.getValue() instanceof String) {
            obj.setFechaObtencion((String)member.getValue());
          }
          break;
        case "tipo":
          if (member.getValue() instanceof String) {
            obj.setTipo(mx.gob.sfp.dgti.validators.valdatoscurriculares.util.EnumTipoDocumento.valueOf((String)member.getValue()));
          }
          break;
      }
    }
  }

  public static void toJson(DocumentoObtenidoDTO obj, JsonObject json) {
    toJson(obj, json.getMap());
  }

  public static void toJson(DocumentoObtenidoDTO obj, java.util.Map<String, Object> json) {
    if (obj.getFechaObtencion() != null) {
      json.put("fechaObtencion", obj.getFechaObtencion());
    }
    if (obj.getTipo() != null) {
      json.put("tipo", obj.getTipo().name());
    }
  }
}

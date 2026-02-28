package mx.gob.sfp.dgti.validators.valprestamo.dto;

import io.vertx.core.json.JsonObject;
import io.vertx.core.json.JsonArray;
import java.time.Instant;
import java.time.format.DateTimeFormatter;

/**
 * Converter for {@link mx.gob.sfp.dgti.validators.valprestamo.dto.PrestamoComodatoDTO}.
 * NOTE: This class has been automatically generated from the {@link mx.gob.sfp.dgti.validators.valprestamo.dto.PrestamoComodatoDTO} original class using Vert.x codegen.
 */
public class PrestamoComodatoDTOConverter {

  public static void fromJson(Iterable<java.util.Map.Entry<String, Object>> json, PrestamoComodatoDTO obj) {
    for (java.util.Map.Entry<String, Object> member : json) {
      switch (member.getKey()) {
        case "aclaracionesObservaciones":
          if (member.getValue() instanceof String) {
            obj.setAclaracionesObservaciones((String)member.getValue());
          }
          break;
        case "encabezado":
          if (member.getValue() instanceof JsonObject) {
            obj.setEncabezado(new mx.gob.sfp.dgti.declaracion.dto.base.EncabezadoDTO((JsonObject)member.getValue()));
          }
          break;
        case "ninguno":
          if (member.getValue() instanceof Boolean) {
            obj.setNinguno((Boolean)member.getValue());
          }
          break;
        case "prestamo":
          if (member.getValue() instanceof JsonArray) {
            java.util.ArrayList<mx.gob.sfp.dgti.validators.valprestamo.dto.PrestamoDTO> list =  new java.util.ArrayList<>();
            ((Iterable<Object>)member.getValue()).forEach( item -> {
              if (item instanceof JsonObject)
                list.add(new mx.gob.sfp.dgti.validators.valprestamo.dto.PrestamoDTO((JsonObject)item));
            });
            obj.setPrestamo(list);
          }
          break;
      }
    }
  }

  public static void toJson(PrestamoComodatoDTO obj, JsonObject json) {
    toJson(obj, json.getMap());
  }

  public static void toJson(PrestamoComodatoDTO obj, java.util.Map<String, Object> json) {
    if (obj.getAclaracionesObservaciones() != null) {
      json.put("aclaracionesObservaciones", obj.getAclaracionesObservaciones());
    }
    if (obj.getEncabezado() != null) {
      json.put("encabezado", obj.getEncabezado().toJson());
    }
    if (obj.getNinguno() != null) {
      json.put("ninguno", obj.getNinguno());
    }
    if (obj.getPrestamo() != null) {
      JsonArray array = new JsonArray();
      obj.getPrestamo().forEach(item -> array.add(item.toJson()));
      json.put("prestamo", array);
    }
  }
}

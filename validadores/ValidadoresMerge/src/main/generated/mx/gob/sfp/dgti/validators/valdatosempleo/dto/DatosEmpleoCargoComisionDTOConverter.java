package mx.gob.sfp.dgti.validators.valdatosempleo.dto;

import io.vertx.core.json.JsonObject;
import io.vertx.core.json.JsonArray;
import java.time.Instant;
import java.time.format.DateTimeFormatter;

/**
 * Converter for {@link mx.gob.sfp.dgti.validators.valdatosempleo.dto.DatosEmpleoCargoComisionDTO}.
 * NOTE: This class has been automatically generated from the {@link mx.gob.sfp.dgti.validators.valdatosempleo.dto.DatosEmpleoCargoComisionDTO} original class using Vert.x codegen.
 */
public class DatosEmpleoCargoComisionDTOConverter {

  public static void fromJson(Iterable<java.util.Map.Entry<String, Object>> json, DatosEmpleoCargoComisionDTO obj) {
    for (java.util.Map.Entry<String, Object> member : json) {
      switch (member.getKey()) {
        case "aclaracionesObservaciones":
          if (member.getValue() instanceof String) {
            obj.setAclaracionesObservaciones((String)member.getValue());
          }
          break;
        case "empleoCargoComision":
          if (member.getValue() instanceof JsonArray) {
            java.util.ArrayList<mx.gob.sfp.dgti.validators.valdatosempleo.dto.EmpleoCargoComisionDTO> list =  new java.util.ArrayList<>();
            ((Iterable<Object>)member.getValue()).forEach( item -> {
              if (item instanceof JsonObject)
                list.add(new mx.gob.sfp.dgti.validators.valdatosempleo.dto.EmpleoCargoComisionDTO((JsonObject)item));
            });
            obj.setEmpleoCargoComision(list);
          }
          break;
        case "encabezado":
          if (member.getValue() instanceof JsonObject) {
            obj.setEncabezado(new mx.gob.sfp.dgti.declaracion.dto.base.EncabezadoDTO((JsonObject)member.getValue()));
          }
          break;
      }
    }
  }

  public static void toJson(DatosEmpleoCargoComisionDTO obj, JsonObject json) {
    toJson(obj, json.getMap());
  }

  public static void toJson(DatosEmpleoCargoComisionDTO obj, java.util.Map<String, Object> json) {
    if (obj.getAclaracionesObservaciones() != null) {
      json.put("aclaracionesObservaciones", obj.getAclaracionesObservaciones());
    }
    if (obj.getEmpleoCargoComision() != null) {
      JsonArray array = new JsonArray();
      obj.getEmpleoCargoComision().forEach(item -> array.add(item.toJson()));
      json.put("empleoCargoComision", array);
    }
    if (obj.getEncabezado() != null) {
      json.put("encabezado", obj.getEncabezado().toJson());
    }
  }
}

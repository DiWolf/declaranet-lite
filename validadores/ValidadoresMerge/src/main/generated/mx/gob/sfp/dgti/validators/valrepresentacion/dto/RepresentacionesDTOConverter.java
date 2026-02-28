package mx.gob.sfp.dgti.validators.valrepresentacion.dto;

import io.vertx.core.json.JsonObject;
import io.vertx.core.json.JsonArray;
import java.time.Instant;
import java.time.format.DateTimeFormatter;

/**
 * Converter for {@link mx.gob.sfp.dgti.validators.valrepresentacion.dto.RepresentacionesDTO}.
 * NOTE: This class has been automatically generated from the {@link mx.gob.sfp.dgti.validators.valrepresentacion.dto.RepresentacionesDTO} original class using Vert.x codegen.
 */
public class RepresentacionesDTOConverter {

  public static void fromJson(Iterable<java.util.Map.Entry<String, Object>> json, RepresentacionesDTO obj) {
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
        case "representaciones":
          if (member.getValue() instanceof JsonArray) {
            java.util.ArrayList<mx.gob.sfp.dgti.validators.valrepresentacion.dto.RepresentacionDTO> list =  new java.util.ArrayList<>();
            ((Iterable<Object>)member.getValue()).forEach( item -> {
              if (item instanceof JsonObject)
                list.add(new mx.gob.sfp.dgti.validators.valrepresentacion.dto.RepresentacionDTO((JsonObject)item));
            });
            obj.setRepresentaciones(list);
          }
          break;
      }
    }
  }

  public static void toJson(RepresentacionesDTO obj, JsonObject json) {
    toJson(obj, json.getMap());
  }

  public static void toJson(RepresentacionesDTO obj, java.util.Map<String, Object> json) {
    if (obj.getAclaracionesObservaciones() != null) {
      json.put("aclaracionesObservaciones", obj.getAclaracionesObservaciones());
    }
    if (obj.getEncabezado() != null) {
      json.put("encabezado", obj.getEncabezado().toJson());
    }
    json.put("ninguno", obj.isNinguno());
    if (obj.getRepresentaciones() != null) {
      JsonArray array = new JsonArray();
      obj.getRepresentaciones().forEach(item -> array.add(item.toJson()));
      json.put("representaciones", array);
    }
  }
}

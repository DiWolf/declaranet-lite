package mx.gob.sfp.dgti.validators.valdependientesecon.dto;

import io.vertx.core.json.JsonObject;
import io.vertx.core.json.JsonArray;
import java.time.Instant;
import java.time.format.DateTimeFormatter;

/**
 * Converter for {@link mx.gob.sfp.dgti.validators.valdependientesecon.dto.DatosDependientesEconDTO}.
 * NOTE: This class has been automatically generated from the {@link mx.gob.sfp.dgti.validators.valdependientesecon.dto.DatosDependientesEconDTO} original class using Vert.x codegen.
 */
public class DatosDependientesEconDTOConverter {

  public static void fromJson(Iterable<java.util.Map.Entry<String, Object>> json, DatosDependientesEconDTO obj) {
    for (java.util.Map.Entry<String, Object> member : json) {
      switch (member.getKey()) {
        case "aclaracionesObservaciones":
          if (member.getValue() instanceof String) {
            obj.setAclaracionesObservaciones((String)member.getValue());
          }
          break;
        case "datosDependientesEconomicos":
          if (member.getValue() instanceof JsonArray) {
            java.util.ArrayList<mx.gob.sfp.dgti.validators.valdependientesecon.dto.DatosDependienteEconDTO> list =  new java.util.ArrayList<>();
            ((Iterable<Object>)member.getValue()).forEach( item -> {
              if (item instanceof JsonObject)
                list.add(new mx.gob.sfp.dgti.validators.valdependientesecon.dto.DatosDependienteEconDTO((JsonObject)item));
            });
            obj.setDatosDependientesEconomicos(list);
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
      }
    }
  }

  public static void toJson(DatosDependientesEconDTO obj, JsonObject json) {
    toJson(obj, json.getMap());
  }

  public static void toJson(DatosDependientesEconDTO obj, java.util.Map<String, Object> json) {
    if (obj.getAclaracionesObservaciones() != null) {
      json.put("aclaracionesObservaciones", obj.getAclaracionesObservaciones());
    }
    if (obj.getDatosDependientesEconomicos() != null) {
      JsonArray array = new JsonArray();
      obj.getDatosDependientesEconomicos().forEach(item -> array.add(item.toJson()));
      json.put("datosDependientesEconomicos", array);
    }
    if (obj.getEncabezado() != null) {
      json.put("encabezado", obj.getEncabezado().toJson());
    }
    json.put("ninguno", obj.isNinguno());
  }
}

package mx.gob.sfp.dgti.validators.valdetalleaviso.dto;

import io.vertx.core.json.JsonObject;
import io.vertx.core.json.JsonArray;
import java.time.Instant;
import java.time.format.DateTimeFormatter;

/**
 * Converter for {@link mx.gob.sfp.dgti.validators.valdetalleaviso.dto.DetalleAvisoDTO}.
 * NOTE: This class has been automatically generated from the {@link mx.gob.sfp.dgti.validators.valdetalleaviso.dto.DetalleAvisoDTO} original class using Vert.x codegen.
 */
public class DetalleAvisoDTOConverter {

  public static void fromJson(Iterable<java.util.Map.Entry<String, Object>> json, DetalleAvisoDTO obj) {
    for (java.util.Map.Entry<String, Object> member : json) {
      switch (member.getKey()) {
        case "aclaracionesObservaciones":
          if (member.getValue() instanceof String) {
            obj.setAclaracionesObservaciones((String)member.getValue());
          }
          break;
        case "empleoCargoComisionConcluye":
          if (member.getValue() instanceof JsonObject) {
            obj.setEmpleoCargoComisionConcluye(new mx.gob.sfp.dgti.validators.valdetalleaviso.dto.EmpleoConcluyeDTO((JsonObject)member.getValue()));
          }
          break;
        case "empleoCargoComisionInicia":
          if (member.getValue() instanceof JsonObject) {
            obj.setEmpleoCargoComisionInicia(new mx.gob.sfp.dgti.validators.valdetalleaviso.dto.EmpleoIniciaDTO((JsonObject)member.getValue()));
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

  public static void toJson(DetalleAvisoDTO obj, JsonObject json) {
    toJson(obj, json.getMap());
  }

  public static void toJson(DetalleAvisoDTO obj, java.util.Map<String, Object> json) {
    if (obj.getAclaracionesObservaciones() != null) {
      json.put("aclaracionesObservaciones", obj.getAclaracionesObservaciones());
    }
    if (obj.getEmpleoCargoComisionConcluye() != null) {
      json.put("empleoCargoComisionConcluye", obj.getEmpleoCargoComisionConcluye().toJson());
    }
    if (obj.getEmpleoCargoComisionInicia() != null) {
      json.put("empleoCargoComisionInicia", obj.getEmpleoCargoComisionInicia().toJson());
    }
    if (obj.getEncabezado() != null) {
      json.put("encabezado", obj.getEncabezado().toJson());
    }
  }
}

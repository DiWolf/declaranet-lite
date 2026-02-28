package mx.gob.sfp.dgti.validators.valdatoscurriculares.dto;

import io.vertx.core.json.JsonObject;
import io.vertx.core.json.JsonArray;
import java.time.Instant;
import java.time.format.DateTimeFormatter;

/**
 * Converter for {@link mx.gob.sfp.dgti.validators.valdatoscurriculares.dto.DatosCurricularesDTO}.
 * NOTE: This class has been automatically generated from the {@link mx.gob.sfp.dgti.validators.valdatoscurriculares.dto.DatosCurricularesDTO} original class using Vert.x codegen.
 */
public class DatosCurricularesDTOConverter {

  public static void fromJson(Iterable<java.util.Map.Entry<String, Object>> json, DatosCurricularesDTO obj) {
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
        case "escolaridad":
          if (member.getValue() instanceof JsonArray) {
            java.util.ArrayList<mx.gob.sfp.dgti.validators.valdatoscurriculares.dto.DatoCurricularDTO> list =  new java.util.ArrayList<>();
            ((Iterable<Object>)member.getValue()).forEach( item -> {
              if (item instanceof JsonObject)
                list.add(new mx.gob.sfp.dgti.validators.valdatoscurriculares.dto.DatoCurricularDTO((JsonObject)item));
            });
            obj.setEscolaridad(list);
          }
          break;
      }
    }
  }

  public static void toJson(DatosCurricularesDTO obj, JsonObject json) {
    toJson(obj, json.getMap());
  }

  public static void toJson(DatosCurricularesDTO obj, java.util.Map<String, Object> json) {
    if (obj.getAclaracionesObservaciones() != null) {
      json.put("aclaracionesObservaciones", obj.getAclaracionesObservaciones());
    }
    if (obj.getEncabezado() != null) {
      json.put("encabezado", obj.getEncabezado().toJson());
    }
    if (obj.getEscolaridad() != null) {
      JsonArray array = new JsonArray();
      obj.getEscolaridad().forEach(item -> array.add(item.toJson()));
      json.put("escolaridad", array);
    }
  }
}

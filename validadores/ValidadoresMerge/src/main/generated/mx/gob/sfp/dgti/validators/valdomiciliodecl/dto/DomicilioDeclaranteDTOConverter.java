package mx.gob.sfp.dgti.validators.valdomiciliodecl.dto;

import io.vertx.core.json.JsonObject;
import io.vertx.core.json.JsonArray;
import java.time.Instant;
import java.time.format.DateTimeFormatter;

/**
 * Converter for {@link mx.gob.sfp.dgti.validators.valdomiciliodecl.dto.DomicilioDeclaranteDTO}.
 * NOTE: This class has been automatically generated from the {@link mx.gob.sfp.dgti.validators.valdomiciliodecl.dto.DomicilioDeclaranteDTO} original class using Vert.x codegen.
 */
public class DomicilioDeclaranteDTOConverter {

  public static void fromJson(Iterable<java.util.Map.Entry<String, Object>> json, DomicilioDeclaranteDTO obj) {
    for (java.util.Map.Entry<String, Object> member : json) {
      switch (member.getKey()) {
        case "aclaracionesObservaciones":
          if (member.getValue() instanceof String) {
            obj.setAclaracionesObservaciones((String)member.getValue());
          }
          break;
        case "domicilio":
          if (member.getValue() instanceof JsonObject) {
            obj.setDomicilio(new mx.gob.sfp.dgti.declaracion.dto.general.DomicilioDTO((JsonObject)member.getValue()));
          }
          break;
        case "encabezado":
          if (member.getValue() instanceof JsonObject) {
            obj.setEncabezado(new mx.gob.sfp.dgti.declaracion.dto.base.EncabezadoDTO((JsonObject)member.getValue()));
          }
          break;
        case "verificar":
          if (member.getValue() instanceof Boolean) {
            obj.setVerificar((Boolean)member.getValue());
          }
          break;
      }
    }
  }

  public static void toJson(DomicilioDeclaranteDTO obj, JsonObject json) {
    toJson(obj, json.getMap());
  }

  public static void toJson(DomicilioDeclaranteDTO obj, java.util.Map<String, Object> json) {
    if (obj.getAclaracionesObservaciones() != null) {
      json.put("aclaracionesObservaciones", obj.getAclaracionesObservaciones());
    }
    if (obj.getDomicilio() != null) {
      json.put("domicilio", obj.getDomicilio().toJson());
    }
    if (obj.getEncabezado() != null) {
      json.put("encabezado", obj.getEncabezado().toJson());
    }
    json.put("verificar", obj.isVerificar());
  }
}

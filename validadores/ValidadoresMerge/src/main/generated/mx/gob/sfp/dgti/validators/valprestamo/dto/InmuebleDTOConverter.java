package mx.gob.sfp.dgti.validators.valprestamo.dto;

import io.vertx.core.json.JsonObject;
import io.vertx.core.json.JsonArray;
import java.time.Instant;
import java.time.format.DateTimeFormatter;

/**
 * Converter for {@link mx.gob.sfp.dgti.validators.valprestamo.dto.InmuebleDTO}.
 * NOTE: This class has been automatically generated from the {@link mx.gob.sfp.dgti.validators.valprestamo.dto.InmuebleDTO} original class using Vert.x codegen.
 */
public class InmuebleDTOConverter {

  public static void fromJson(Iterable<java.util.Map.Entry<String, Object>> json, InmuebleDTO obj) {
    for (java.util.Map.Entry<String, Object> member : json) {
      switch (member.getKey()) {
        case "domicilio":
          if (member.getValue() instanceof JsonObject) {
            obj.setDomicilio(new mx.gob.sfp.dgti.declaracion.dto.general.DomicilioDTO((JsonObject)member.getValue()));
          }
          break;
        case "tipoInmueble":
          if (member.getValue() instanceof JsonObject) {
            obj.setTipoInmueble(new mx.gob.sfp.dgti.declaracion.dto.individual.CatalogoDTO((JsonObject)member.getValue()));
          }
          break;
        case "tipoInmuebleOtro":
          if (member.getValue() instanceof String) {
            obj.setTipoInmuebleOtro((String)member.getValue());
          }
          break;
      }
    }
  }

  public static void toJson(InmuebleDTO obj, JsonObject json) {
    toJson(obj, json.getMap());
  }

  public static void toJson(InmuebleDTO obj, java.util.Map<String, Object> json) {
    if (obj.getDomicilio() != null) {
      json.put("domicilio", obj.getDomicilio().toJson());
    }
    if (obj.getTipoInmueble() != null) {
      json.put("tipoInmueble", obj.getTipoInmueble().toJson());
    }
    if (obj.getTipoInmuebleOtro() != null) {
      json.put("tipoInmuebleOtro", obj.getTipoInmuebleOtro());
    }
  }
}

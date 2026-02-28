package mx.gob.sfp.dgti.validators.valdependientesecon.dto;

import io.vertx.core.json.JsonObject;
import io.vertx.core.json.JsonArray;
import java.time.Instant;
import java.time.format.DateTimeFormatter;

/**
 * Converter for {@link mx.gob.sfp.dgti.validators.valdependientesecon.dto.DomicilioDepEconDTO}.
 * NOTE: This class has been automatically generated from the {@link mx.gob.sfp.dgti.validators.valdependientesecon.dto.DomicilioDepEconDTO} original class using Vert.x codegen.
 */
public class DomicilioDepEconDTOConverter {

  public static void fromJson(Iterable<java.util.Map.Entry<String, Object>> json, DomicilioDepEconDTO obj) {
    for (java.util.Map.Entry<String, Object> member : json) {
      switch (member.getKey()) {
        case "domicilio":
          if (member.getValue() instanceof JsonObject) {
            obj.setDomicilio(new mx.gob.sfp.dgti.declaracion.dto.general.DomicilioDTO((JsonObject)member.getValue()));
          }
          break;
        case "lugarDondeReside":
          if (member.getValue() instanceof String) {
            obj.setLugarDondeReside(mx.gob.sfp.dgti.declaracion.enums.catalogos.EnumLugarReside.valueOf((String)member.getValue()));
          }
          break;
      }
    }
  }

  public static void toJson(DomicilioDepEconDTO obj, JsonObject json) {
    toJson(obj, json.getMap());
  }

  public static void toJson(DomicilioDepEconDTO obj, java.util.Map<String, Object> json) {
    if (obj.getDomicilio() != null) {
      json.put("domicilio", obj.getDomicilio().toJson());
    }
    if (obj.getLugarDondeReside() != null) {
      json.put("lugarDondeReside", obj.getLugarDondeReside().name());
    }
  }
}

package mx.gob.sfp.dgti.validators.valprestamo.dto;

import io.vertx.core.json.JsonObject;
import io.vertx.core.json.JsonArray;
import java.time.Instant;
import java.time.format.DateTimeFormatter;

/**
 * Converter for {@link mx.gob.sfp.dgti.validators.valprestamo.dto.PrestamoDTO}.
 * NOTE: This class has been automatically generated from the {@link mx.gob.sfp.dgti.validators.valprestamo.dto.PrestamoDTO} original class using Vert.x codegen.
 */
public class PrestamoDTOConverter {

  public static void fromJson(Iterable<java.util.Map.Entry<String, Object>> json, PrestamoDTO obj) {
    for (java.util.Map.Entry<String, Object> member : json) {
      switch (member.getKey()) {
        case "duenoTitular":
          if (member.getValue() instanceof JsonObject) {
            obj.setDuenoTitular(new mx.gob.sfp.dgti.declaracion.dto.individual.PersonaDTO((JsonObject)member.getValue()));
          }
          break;
        case "id":
          if (member.getValue() instanceof String) {
            obj.setId((String)member.getValue());
          }
          break;
        case "idPosicionVista":
          if (member.getValue() instanceof String) {
            obj.setIdPosicionVista((String)member.getValue());
          }
          break;
        case "inmueble":
          if (member.getValue() instanceof JsonObject) {
            obj.setInmueble(new mx.gob.sfp.dgti.validators.valprestamo.dto.InmuebleDTO((JsonObject)member.getValue()));
          }
          break;
        case "registroHistorico":
          if (member.getValue() instanceof Boolean) {
            obj.setRegistroHistorico((Boolean)member.getValue());
          }
          break;
        case "relacionConTitular":
          if (member.getValue() instanceof String) {
            obj.setRelacionConTitular((String)member.getValue());
          }
          break;
        case "tipoBien":
          if (member.getValue() instanceof String) {
            obj.setTipoBien(mx.gob.sfp.dgti.declaracion.enums.catalogos.EnumTipoBienPrestamo.valueOf((String)member.getValue()));
          }
          break;
        case "tipoOperacion":
          if (member.getValue() instanceof String) {
            obj.setTipoOperacion(mx.gob.sfp.dgti.declaracion.enums.catalogos.EnumTipoOperacion.valueOf((String)member.getValue()));
          }
          break;
        case "vehiculo":
          if (member.getValue() instanceof JsonObject) {
            obj.setVehiculo(new mx.gob.sfp.dgti.declaracion.dto.general.VehiculoDTO((JsonObject)member.getValue()));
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

  public static void toJson(PrestamoDTO obj, JsonObject json) {
    toJson(obj, json.getMap());
  }

  public static void toJson(PrestamoDTO obj, java.util.Map<String, Object> json) {
    if (obj.getDuenoTitular() != null) {
      json.put("duenoTitular", obj.getDuenoTitular().toJson());
    }
    if (obj.getId() != null) {
      json.put("id", obj.getId());
    }
    if (obj.getIdPosicionVista() != null) {
      json.put("idPosicionVista", obj.getIdPosicionVista());
    }
    if (obj.getInmueble() != null) {
      json.put("inmueble", obj.getInmueble().toJson());
    }
    json.put("registroHistorico", obj.isRegistroHistorico());
    if (obj.getRelacionConTitular() != null) {
      json.put("relacionConTitular", obj.getRelacionConTitular());
    }
    if (obj.getTipoBien() != null) {
      json.put("tipoBien", obj.getTipoBien().name());
    }
    if (obj.getTipoOperacion() != null) {
      json.put("tipoOperacion", obj.getTipoOperacion().name());
    }
    if (obj.getVehiculo() != null) {
      json.put("vehiculo", obj.getVehiculo().toJson());
    }
    json.put("verificar", obj.isVerificar());
  }
}

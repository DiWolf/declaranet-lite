package mx.gob.sfp.dgti.validators.valinversioncb.dto;

import io.vertx.core.json.JsonObject;
import io.vertx.core.json.JsonArray;
import java.time.Instant;
import java.time.format.DateTimeFormatter;

/**
 * Converter for {@link mx.gob.sfp.dgti.validators.valinversioncb.dto.InversionDTO}.
 * NOTE: This class has been automatically generated from the {@link mx.gob.sfp.dgti.validators.valinversioncb.dto.InversionDTO} original class using Vert.x codegen.
 */
public class InversionDTOConverter {

  public static void fromJson(Iterable<java.util.Map.Entry<String, Object>> json, InversionDTO obj) {
    for (java.util.Map.Entry<String, Object> member : json) {
      switch (member.getKey()) {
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
        case "localizacionInversion":
          if (member.getValue() instanceof JsonObject) {
            obj.setLocalizacionInversion(new mx.gob.sfp.dgti.declaracion.dto.individual.LocalizacionInversionDTO((JsonObject)member.getValue()));
          }
          break;
        case "numeroCuentaContrato":
          if (member.getValue() instanceof String) {
            obj.setNumeroCuentaContrato((String)member.getValue());
          }
          break;
        case "registroHistorico":
          if (member.getValue() instanceof Boolean) {
            obj.setRegistroHistorico((Boolean)member.getValue());
          }
          break;
        case "saldo":
          if (member.getValue() instanceof JsonObject) {
            obj.setSaldo(new mx.gob.sfp.dgti.declaracion.dto.individual.MontoMonedaDTO((JsonObject)member.getValue()));
          }
          break;
        case "subTipoInversion":
          if (member.getValue() instanceof JsonObject) {
            obj.setSubTipoInversion(new mx.gob.sfp.dgti.declaracion.dto.individual.CatalogoFkDTO((JsonObject)member.getValue()));
          }
          break;
        case "terceros":
          if (member.getValue() instanceof JsonArray) {
            java.util.ArrayList<mx.gob.sfp.dgti.declaracion.dto.individual.PersonaDTO> list =  new java.util.ArrayList<>();
            ((Iterable<Object>)member.getValue()).forEach( item -> {
              if (item instanceof JsonObject)
                list.add(new mx.gob.sfp.dgti.declaracion.dto.individual.PersonaDTO((JsonObject)item));
            });
            obj.setTerceros(list);
          }
          break;
        case "tipoInversion":
          if (member.getValue() instanceof JsonObject) {
            obj.setTipoInversion(new mx.gob.sfp.dgti.declaracion.dto.individual.CatalogoDTO((JsonObject)member.getValue()));
          }
          break;
        case "tipoOperacion":
          if (member.getValue() instanceof String) {
            obj.setTipoOperacion(mx.gob.sfp.dgti.declaracion.enums.catalogos.EnumTipoOperacion.valueOf((String)member.getValue()));
          }
          break;
        case "titular":
          if (member.getValue() instanceof JsonObject) {
            obj.setTitular(new mx.gob.sfp.dgti.declaracion.dto.individual.CatalogoUnoDTO((JsonObject)member.getValue()));
          }
          break;
        case "ubicacion":
          if (member.getValue() instanceof String) {
            obj.setUbicacion(mx.gob.sfp.dgti.declaracion.enums.catalogos.EnumUbicacion.valueOf((String)member.getValue()));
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

  public static void toJson(InversionDTO obj, JsonObject json) {
    toJson(obj, json.getMap());
  }

  public static void toJson(InversionDTO obj, java.util.Map<String, Object> json) {
    if (obj.getId() != null) {
      json.put("id", obj.getId());
    }
    if (obj.getIdPosicionVista() != null) {
      json.put("idPosicionVista", obj.getIdPosicionVista());
    }
    if (obj.getLocalizacionInversion() != null) {
      json.put("localizacionInversion", obj.getLocalizacionInversion().toJson());
    }
    if (obj.getNumeroCuentaContrato() != null) {
      json.put("numeroCuentaContrato", obj.getNumeroCuentaContrato());
    }
    json.put("registroHistorico", obj.isRegistroHistorico());
    if (obj.getSaldo() != null) {
      json.put("saldo", obj.getSaldo().toJson());
    }
    if (obj.getSubTipoInversion() != null) {
      json.put("subTipoInversion", obj.getSubTipoInversion().toJson());
    }
    if (obj.getTerceros() != null) {
      JsonArray array = new JsonArray();
      obj.getTerceros().forEach(item -> array.add(item.toJson()));
      json.put("terceros", array);
    }
    if (obj.getTipoInversion() != null) {
      json.put("tipoInversion", obj.getTipoInversion().toJson());
    }
    if (obj.getTipoOperacion() != null) {
      json.put("tipoOperacion", obj.getTipoOperacion().name());
    }
    if (obj.getTitular() != null) {
      json.put("titular", obj.getTitular().toJson());
    }
    if (obj.getUbicacion() != null) {
      json.put("ubicacion", obj.getUbicacion().name());
    }
    json.put("verificar", obj.isVerificar());
  }
}

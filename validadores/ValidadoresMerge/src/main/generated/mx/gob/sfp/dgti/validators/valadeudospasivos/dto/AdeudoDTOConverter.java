package mx.gob.sfp.dgti.validators.valadeudospasivos.dto;

import io.vertx.core.json.JsonObject;
import io.vertx.core.json.JsonArray;
import java.time.Instant;
import java.time.format.DateTimeFormatter;

/**
 * Converter for {@link mx.gob.sfp.dgti.validators.valadeudospasivos.dto.AdeudoDTO}.
 * NOTE: This class has been automatically generated from the {@link mx.gob.sfp.dgti.validators.valadeudospasivos.dto.AdeudoDTO} original class using Vert.x codegen.
 */
public class AdeudoDTOConverter {

  public static void fromJson(Iterable<java.util.Map.Entry<String, Object>> json, AdeudoDTO obj) {
    for (java.util.Map.Entry<String, Object> member : json) {
      switch (member.getKey()) {
        case "fechaAdquisicion":
          if (member.getValue() instanceof String) {
            obj.setFechaAdquisicion((String)member.getValue());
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
        case "montoOriginal":
          if (member.getValue() instanceof JsonObject) {
            obj.setMontoOriginal(new mx.gob.sfp.dgti.declaracion.dto.individual.MontoMonedaDTO((JsonObject)member.getValue()));
          }
          break;
        case "numeroCuentaContrato":
          if (member.getValue() instanceof String) {
            obj.setNumeroCuentaContrato((String)member.getValue());
          }
          break;
        case "otorganteCredito":
          if (member.getValue() instanceof JsonObject) {
            obj.setOtorganteCredito(new mx.gob.sfp.dgti.declaracion.dto.individual.PersonaDTO((JsonObject)member.getValue()));
          }
          break;
        case "paisAdeudo":
          if (member.getValue() instanceof JsonObject) {
            obj.setPaisAdeudo(new mx.gob.sfp.dgti.declaracion.dto.individual.CatalogoDTO((JsonObject)member.getValue()));
          }
          break;
        case "registroHistorico":
          if (member.getValue() instanceof Boolean) {
            obj.setRegistroHistorico((Boolean)member.getValue());
          }
          break;
        case "saldoInsoluto":
          if (member.getValue() instanceof Number) {
            obj.setSaldoInsoluto(((Number)member.getValue()).intValue());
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
        case "tipoAdeudo":
          if (member.getValue() instanceof JsonObject) {
            obj.setTipoAdeudo(new mx.gob.sfp.dgti.declaracion.dto.individual.CatalogoDTO((JsonObject)member.getValue()));
          }
          break;
        case "tipoAdeudoOtro":
          if (member.getValue() instanceof String) {
            obj.setTipoAdeudoOtro((String)member.getValue());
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
        case "verificar":
          if (member.getValue() instanceof Boolean) {
            obj.setVerificar((Boolean)member.getValue());
          }
          break;
      }
    }
  }

  public static void toJson(AdeudoDTO obj, JsonObject json) {
    toJson(obj, json.getMap());
  }

  public static void toJson(AdeudoDTO obj, java.util.Map<String, Object> json) {
    if (obj.getFechaAdquisicion() != null) {
      json.put("fechaAdquisicion", obj.getFechaAdquisicion());
    }
    if (obj.getId() != null) {
      json.put("id", obj.getId());
    }
    if (obj.getIdPosicionVista() != null) {
      json.put("idPosicionVista", obj.getIdPosicionVista());
    }
    if (obj.getMontoOriginal() != null) {
      json.put("montoOriginal", obj.getMontoOriginal().toJson());
    }
    if (obj.getNumeroCuentaContrato() != null) {
      json.put("numeroCuentaContrato", obj.getNumeroCuentaContrato());
    }
    if (obj.getOtorganteCredito() != null) {
      json.put("otorganteCredito", obj.getOtorganteCredito().toJson());
    }
    if (obj.getPaisAdeudo() != null) {
      json.put("paisAdeudo", obj.getPaisAdeudo().toJson());
    }
    json.put("registroHistorico", obj.isRegistroHistorico());
    if (obj.getSaldoInsoluto() != null) {
      json.put("saldoInsoluto", obj.getSaldoInsoluto());
    }
    if (obj.getTerceros() != null) {
      JsonArray array = new JsonArray();
      obj.getTerceros().forEach(item -> array.add(item.toJson()));
      json.put("terceros", array);
    }
    if (obj.getTipoAdeudo() != null) {
      json.put("tipoAdeudo", obj.getTipoAdeudo().toJson());
    }
    if (obj.getTipoAdeudoOtro() != null) {
      json.put("tipoAdeudoOtro", obj.getTipoAdeudoOtro());
    }
    if (obj.getTipoOperacion() != null) {
      json.put("tipoOperacion", obj.getTipoOperacion().name());
    }
    if (obj.getTitular() != null) {
      json.put("titular", obj.getTitular().toJson());
    }
    json.put("verificar", obj.isVerificar());
  }
}

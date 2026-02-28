package mx.gob.sfp.dgti.validators.valrepresentacion.dto;

import io.vertx.core.json.JsonObject;
import io.vertx.core.json.JsonArray;
import java.time.Instant;
import java.time.format.DateTimeFormatter;

/**
 * Converter for {@link mx.gob.sfp.dgti.validators.valrepresentacion.dto.RepresentacionDTO}.
 * NOTE: This class has been automatically generated from the {@link mx.gob.sfp.dgti.validators.valrepresentacion.dto.RepresentacionDTO} original class using Vert.x codegen.
 */
public class RepresentacionDTOConverter {

  public static void fromJson(Iterable<java.util.Map.Entry<String, Object>> json, RepresentacionDTO obj) {
    for (java.util.Map.Entry<String, Object> member : json) {
      switch (member.getKey()) {
        case "fechaInicioRepresentacion":
          if (member.getValue() instanceof String) {
            obj.setFechaInicioRepresentacion((String)member.getValue());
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
        case "localizacion":
          if (member.getValue() instanceof JsonObject) {
            obj.setLocalizacion(new mx.gob.sfp.dgti.declaracion.dto.general.LocalizacionDTO((JsonObject)member.getValue()));
          }
          break;
        case "montoMensual":
          if (member.getValue() instanceof JsonObject) {
            obj.setMontoMensual(new mx.gob.sfp.dgti.declaracion.dto.individual.MontoMonedaDTO((JsonObject)member.getValue()));
          }
          break;
        case "participante":
          if (member.getValue() instanceof String) {
            obj.setParticipante(mx.gob.sfp.dgti.declaracion.enums.catalogos.EnumParticipante.valueOf((String)member.getValue()));
          }
          break;
        case "recibeRemuneracion":
          if (member.getValue() instanceof Boolean) {
            obj.setRecibeRemuneracion((Boolean)member.getValue());
          }
          break;
        case "registroHistorico":
          if (member.getValue() instanceof Boolean) {
            obj.setRegistroHistorico((Boolean)member.getValue());
          }
          break;
        case "representanteRepresentado":
          if (member.getValue() instanceof JsonObject) {
            obj.setRepresentanteRepresentado(new mx.gob.sfp.dgti.declaracion.dto.individual.PersonaDTO((JsonObject)member.getValue()));
          }
          break;
        case "sector":
          if (member.getValue() instanceof JsonObject) {
            obj.setSector(new mx.gob.sfp.dgti.declaracion.dto.individual.CatalogoDTO((JsonObject)member.getValue()));
          }
          break;
        case "sectorOtro":
          if (member.getValue() instanceof String) {
            obj.setSectorOtro((String)member.getValue());
          }
          break;
        case "tipoOperacion":
          if (member.getValue() instanceof String) {
            obj.setTipoOperacion(mx.gob.sfp.dgti.declaracion.enums.catalogos.EnumTipoOperacion.valueOf((String)member.getValue()));
          }
          break;
        case "tipoRepresentacion":
          if (member.getValue() instanceof String) {
            obj.setTipoRepresentacion(mx.gob.sfp.dgti.declaracion.enums.catalogos.EnumTipoRepresentacion.valueOf((String)member.getValue()));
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

  public static void toJson(RepresentacionDTO obj, JsonObject json) {
    toJson(obj, json.getMap());
  }

  public static void toJson(RepresentacionDTO obj, java.util.Map<String, Object> json) {
    if (obj.getFechaInicioRepresentacion() != null) {
      json.put("fechaInicioRepresentacion", obj.getFechaInicioRepresentacion());
    }
    if (obj.getId() != null) {
      json.put("id", obj.getId());
    }
    if (obj.getIdPosicionVista() != null) {
      json.put("idPosicionVista", obj.getIdPosicionVista());
    }
    if (obj.getLocalizacion() != null) {
      json.put("localizacion", obj.getLocalizacion().toJson());
    }
    if (obj.getMontoMensual() != null) {
      json.put("montoMensual", obj.getMontoMensual().toJson());
    }
    if (obj.getParticipante() != null) {
      json.put("participante", obj.getParticipante().name());
    }
    json.put("recibeRemuneracion", obj.isRecibeRemuneracion());
    json.put("registroHistorico", obj.isRegistroHistorico());
    if (obj.getRepresentanteRepresentado() != null) {
      json.put("representanteRepresentado", obj.getRepresentanteRepresentado().toJson());
    }
    if (obj.getSector() != null) {
      json.put("sector", obj.getSector().toJson());
    }
    if (obj.getSectorOtro() != null) {
      json.put("sectorOtro", obj.getSectorOtro());
    }
    if (obj.getTipoOperacion() != null) {
      json.put("tipoOperacion", obj.getTipoOperacion().name());
    }
    if (obj.getTipoRepresentacion() != null) {
      json.put("tipoRepresentacion", obj.getTipoRepresentacion().name());
    }
    json.put("verificar", obj.isVerificar());
  }
}

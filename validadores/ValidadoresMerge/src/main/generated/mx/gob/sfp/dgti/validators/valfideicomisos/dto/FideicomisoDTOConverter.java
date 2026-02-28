package mx.gob.sfp.dgti.validators.valfideicomisos.dto;

import io.vertx.core.json.JsonObject;
import io.vertx.core.json.JsonArray;
import java.time.Instant;
import java.time.format.DateTimeFormatter;

/**
 * Converter for {@link mx.gob.sfp.dgti.validators.valfideicomisos.dto.FideicomisoDTO}.
 * NOTE: This class has been automatically generated from the {@link mx.gob.sfp.dgti.validators.valfideicomisos.dto.FideicomisoDTO} original class using Vert.x codegen.
 */
public class FideicomisoDTOConverter {

  public static void fromJson(Iterable<java.util.Map.Entry<String, Object>> json, FideicomisoDTO obj) {
    for (java.util.Map.Entry<String, Object> member : json) {
      switch (member.getKey()) {
        case "fideicomisario":
          if (member.getValue() instanceof JsonObject) {
            obj.setFideicomisario(new mx.gob.sfp.dgti.declaracion.dto.individual.PersonaDTO((JsonObject)member.getValue()));
          }
          break;
        case "fideicomitente":
          if (member.getValue() instanceof JsonObject) {
            obj.setFideicomitente(new mx.gob.sfp.dgti.declaracion.dto.individual.PersonaDTO((JsonObject)member.getValue()));
          }
          break;
        case "fiduciario":
          if (member.getValue() instanceof JsonObject) {
            obj.setFiduciario(new mx.gob.sfp.dgti.declaracion.dto.individual.PersonaMoralDTO((JsonObject)member.getValue()));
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
          if (member.getValue() instanceof String) {
            obj.setLocalizacion(mx.gob.sfp.dgti.declaracion.enums.catalogos.EnumUbicacion.valueOf((String)member.getValue()));
          }
          break;
        case "participante":
          if (member.getValue() instanceof String) {
            obj.setParticipante(mx.gob.sfp.dgti.declaracion.enums.catalogos.EnumParticipante.valueOf((String)member.getValue()));
          }
          break;
        case "registroHistorico":
          if (member.getValue() instanceof Boolean) {
            obj.setRegistroHistorico((Boolean)member.getValue());
          }
          break;
        case "rfcFideicomiso":
          if (member.getValue() instanceof String) {
            obj.setRfcFideicomiso((String)member.getValue());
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
        case "tipoFideicomiso":
          if (member.getValue() instanceof String) {
            obj.setTipoFideicomiso(mx.gob.sfp.dgti.declaracion.enums.catalogos.EnumTipoFideicomiso.valueOf((String)member.getValue()));
          }
          break;
        case "tipoOperacion":
          if (member.getValue() instanceof String) {
            obj.setTipoOperacion(mx.gob.sfp.dgti.declaracion.enums.catalogos.EnumTipoOperacion.valueOf((String)member.getValue()));
          }
          break;
        case "tipoParticipacion":
          if (member.getValue() instanceof String) {
            obj.setTipoParticipacion(mx.gob.sfp.dgti.declaracion.enums.catalogos.EnumTipoParticipacionF.valueOf((String)member.getValue()));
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

  public static void toJson(FideicomisoDTO obj, JsonObject json) {
    toJson(obj, json.getMap());
  }

  public static void toJson(FideicomisoDTO obj, java.util.Map<String, Object> json) {
    if (obj.getFideicomisario() != null) {
      json.put("fideicomisario", obj.getFideicomisario().toJson());
    }
    if (obj.getFideicomitente() != null) {
      json.put("fideicomitente", obj.getFideicomitente().toJson());
    }
    if (obj.getFiduciario() != null) {
      json.put("fiduciario", obj.getFiduciario().toJson());
    }
    if (obj.getId() != null) {
      json.put("id", obj.getId());
    }
    if (obj.getIdPosicionVista() != null) {
      json.put("idPosicionVista", obj.getIdPosicionVista());
    }
    if (obj.getLocalizacion() != null) {
      json.put("localizacion", obj.getLocalizacion().name());
    }
    if (obj.getParticipante() != null) {
      json.put("participante", obj.getParticipante().name());
    }
    json.put("registroHistorico", obj.isRegistroHistorico());
    if (obj.getRfcFideicomiso() != null) {
      json.put("rfcFideicomiso", obj.getRfcFideicomiso());
    }
    if (obj.getSector() != null) {
      json.put("sector", obj.getSector().toJson());
    }
    if (obj.getSectorOtro() != null) {
      json.put("sectorOtro", obj.getSectorOtro());
    }
    if (obj.getTipoFideicomiso() != null) {
      json.put("tipoFideicomiso", obj.getTipoFideicomiso().name());
    }
    if (obj.getTipoOperacion() != null) {
      json.put("tipoOperacion", obj.getTipoOperacion().name());
    }
    if (obj.getTipoParticipacion() != null) {
      json.put("tipoParticipacion", obj.getTipoParticipacion().name());
    }
    json.put("verificar", obj.isVerificar());
  }
}

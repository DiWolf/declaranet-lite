package mx.gob.sfp.dgti.validators.valparticipacioninst.dto;

import io.vertx.core.json.JsonObject;
import io.vertx.core.json.JsonArray;
import java.time.Instant;
import java.time.format.DateTimeFormatter;

/**
 * Converter for {@link mx.gob.sfp.dgti.validators.valparticipacioninst.dto.ParticipacionDTO}.
 * NOTE: This class has been automatically generated from the {@link mx.gob.sfp.dgti.validators.valparticipacioninst.dto.ParticipacionDTO} original class using Vert.x codegen.
 */
public class ParticipacionDTOConverter {

  public static void fromJson(Iterable<java.util.Map.Entry<String, Object>> json, ParticipacionDTO obj) {
    for (java.util.Map.Entry<String, Object> member : json) {
      switch (member.getKey()) {
        case "fechaInicioParticipacion":
          if (member.getValue() instanceof String) {
            obj.setFechaInicioParticipacion((String)member.getValue());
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
        case "institucion":
          if (member.getValue() instanceof JsonObject) {
            obj.setInstitucion(new mx.gob.sfp.dgti.declaracion.dto.individual.PersonaMoralDTO((JsonObject)member.getValue()));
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
        case "puestoRol":
          if (member.getValue() instanceof String) {
            obj.setPuestoRol((String)member.getValue());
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
        case "tipoInstitucion":
          if (member.getValue() instanceof JsonObject) {
            obj.setTipoInstitucion(new mx.gob.sfp.dgti.declaracion.dto.individual.CatalogoDTO((JsonObject)member.getValue()));
          }
          break;
        case "tipoInstitucionOtro":
          if (member.getValue() instanceof String) {
            obj.setTipoInstitucionOtro((String)member.getValue());
          }
          break;
        case "tipoOperacion":
          if (member.getValue() instanceof String) {
            obj.setTipoOperacion(mx.gob.sfp.dgti.declaracion.enums.catalogos.EnumTipoOperacion.valueOf((String)member.getValue()));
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

  public static void toJson(ParticipacionDTO obj, JsonObject json) {
    toJson(obj, json.getMap());
  }

  public static void toJson(ParticipacionDTO obj, java.util.Map<String, Object> json) {
    if (obj.getFechaInicioParticipacion() != null) {
      json.put("fechaInicioParticipacion", obj.getFechaInicioParticipacion());
    }
    if (obj.getId() != null) {
      json.put("id", obj.getId());
    }
    if (obj.getIdPosicionVista() != null) {
      json.put("idPosicionVista", obj.getIdPosicionVista());
    }
    if (obj.getInstitucion() != null) {
      json.put("institucion", obj.getInstitucion().toJson());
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
    if (obj.getPuestoRol() != null) {
      json.put("puestoRol", obj.getPuestoRol());
    }
    json.put("recibeRemuneracion", obj.isRecibeRemuneracion());
    json.put("registroHistorico", obj.isRegistroHistorico());
    if (obj.getTipoInstitucion() != null) {
      json.put("tipoInstitucion", obj.getTipoInstitucion().toJson());
    }
    if (obj.getTipoInstitucionOtro() != null) {
      json.put("tipoInstitucionOtro", obj.getTipoInstitucionOtro());
    }
    if (obj.getTipoOperacion() != null) {
      json.put("tipoOperacion", obj.getTipoOperacion().name());
    }
    json.put("verificar", obj.isVerificar());
  }
}

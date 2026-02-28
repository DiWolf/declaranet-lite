package mx.gob.sfp.dgti.validators.valapoyobenpub.dto;

import io.vertx.core.json.JsonObject;
import io.vertx.core.json.JsonArray;
import io.vertx.core.Promise;
import java.time.Instant;
import java.time.format.DateTimeFormatter;

/**
 * Converter for {@link mx.gob.sfp.dgti.validators.valapoyobenpub.dto.ApoyoDTO}.
 * NOTE: This class has been automatically generated from the {@link mx.gob.sfp.dgti.validators.valapoyobenpub.dto.ApoyoDTO} original class using Vert.x codegen.
 */
public class ApoyoDTOConverter {

  public static void fromJson(Iterable<java.util.Map.Entry<String, Object>> json, ApoyoDTO obj) {
    for (java.util.Map.Entry<String, Object> member : json) {
      switch (member.getKey()) {
        case "beneficiarioPrograma":
          if (member.getValue() instanceof JsonObject) {
            obj.setBeneficiarioPrograma(new mx.gob.sfp.dgti.declaracion.dto.individual.CatalogoDTO((JsonObject)member.getValue()));
          }
          break;
        case "especifiqueApoyo":
          if (member.getValue() instanceof String) {
            obj.setEspecifiqueApoyo((String)member.getValue());
          }
          break;
        case "formaRecepcion":
          if (member.getValue() instanceof String) {
            obj.setFormaRecepcion(mx.gob.sfp.dgti.declaracion.enums.catalogos.EnumFormaRecepcion.valueOf((String)member.getValue()));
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
        case "institucionOtorgante":
          if (member.getValue() instanceof String) {
            obj.setInstitucionOtorgante((String)member.getValue());
          }
          break;
        case "montoApoyoMensual":
          if (member.getValue() instanceof JsonObject) {
            obj.setMontoApoyoMensual(new mx.gob.sfp.dgti.declaracion.dto.individual.MontoMonedaDTO((JsonObject)member.getValue()));
          }
          break;
        case "nivelOrdenGobierno":
          if (member.getValue() instanceof String) {
            obj.setNivelOrdenGobierno(mx.gob.sfp.dgti.declaracion.enums.catalogos.EnumNivelGobierno.valueOf((String)member.getValue()));
          }
          break;
        case "nombrePrograma":
          if (member.getValue() instanceof String) {
            obj.setNombrePrograma((String)member.getValue());
          }
          break;
        case "registroHistorico":
          if (member.getValue() instanceof Boolean) {
            obj.setRegistroHistorico((Boolean)member.getValue());
          }
          break;
        case "tipoApoyo":
          if (member.getValue() instanceof JsonObject) {
            obj.setTipoApoyo(new mx.gob.sfp.dgti.declaracion.dto.individual.CatalogoDTO((JsonObject)member.getValue()));
          }
          break;
        case "tipoApoyoOtro":
          if (member.getValue() instanceof String) {
            obj.setTipoApoyoOtro((String)member.getValue());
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

  public static void toJson(ApoyoDTO obj, JsonObject json) {
    toJson(obj, json.getMap());
  }

  public static void toJson(ApoyoDTO obj, java.util.Map<String, Object> json) {
    if (obj.getBeneficiarioPrograma() != null) {
      json.put("beneficiarioPrograma", obj.getBeneficiarioPrograma().toJson());
    }
    if (obj.getEspecifiqueApoyo() != null) {
      json.put("especifiqueApoyo", obj.getEspecifiqueApoyo());
    }
    if (obj.getFormaRecepcion() != null) {
      json.put("formaRecepcion", obj.getFormaRecepcion().name());
    }
    if (obj.getId() != null) {
      json.put("id", obj.getId());
    }
    if (obj.getIdPosicionVista() != null) {
      json.put("idPosicionVista", obj.getIdPosicionVista());
    }
    if (obj.getInstitucionOtorgante() != null) {
      json.put("institucionOtorgante", obj.getInstitucionOtorgante());
    }
    if (obj.getMontoApoyoMensual() != null) {
      json.put("montoApoyoMensual", obj.getMontoApoyoMensual().toJson());
    }
    if (obj.getNivelOrdenGobierno() != null) {
      json.put("nivelOrdenGobierno", obj.getNivelOrdenGobierno().name());
    }
    if (obj.getNombrePrograma() != null) {
      json.put("nombrePrograma", obj.getNombrePrograma());
    }
    json.put("registroHistorico", obj.isRegistroHistorico());
    if (obj.getTipoApoyo() != null) {
      json.put("tipoApoyo", obj.getTipoApoyo().toJson());
    }
    if (obj.getTipoApoyoOtro() != null) {
      json.put("tipoApoyoOtro", obj.getTipoApoyoOtro());
    }
    if (obj.getTipoOperacion() != null) {
      json.put("tipoOperacion", obj.getTipoOperacion().name());
    }
    json.put("verificar", obj.isVerificar());
  }
}

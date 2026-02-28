package mx.gob.sfp.dgti.validators.valbenprivados.dto;

import io.vertx.core.json.JsonObject;
import io.vertx.core.json.JsonArray;
import java.time.Instant;
import java.time.format.DateTimeFormatter;

/**
 * Converter for {@link mx.gob.sfp.dgti.validators.valbenprivados.dto.BeneficioDTO}.
 * NOTE: This class has been automatically generated from the {@link mx.gob.sfp.dgti.validators.valbenprivados.dto.BeneficioDTO} original class using Vert.x codegen.
 */
public class BeneficioDTOConverter {

  public static void fromJson(Iterable<java.util.Map.Entry<String, Object>> json, BeneficioDTO obj) {
    for (java.util.Map.Entry<String, Object> member : json) {
      switch (member.getKey()) {
        case "beneficiario":
          if (member.getValue() instanceof JsonObject) {
            obj.setBeneficiario(new mx.gob.sfp.dgti.declaracion.dto.individual.CatalogoDTO((JsonObject)member.getValue()));
          }
          break;
        case "especifiqueBeneficio":
          if (member.getValue() instanceof String) {
            obj.setEspecifiqueBeneficio((String)member.getValue());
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
        case "montoMensualAproximado":
          if (member.getValue() instanceof JsonObject) {
            obj.setMontoMensualAproximado(new mx.gob.sfp.dgti.declaracion.dto.individual.MontoMonedaDTO((JsonObject)member.getValue()));
          }
          break;
        case "otorgante":
          if (member.getValue() instanceof JsonObject) {
            obj.setOtorgante(new mx.gob.sfp.dgti.declaracion.dto.individual.PersonaDTO((JsonObject)member.getValue()));
          }
          break;
        case "registroHistorico":
          if (member.getValue() instanceof Boolean) {
            obj.setRegistroHistorico((Boolean)member.getValue());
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
        case "tipoBeneficio":
          if (member.getValue() instanceof JsonObject) {
            obj.setTipoBeneficio(new mx.gob.sfp.dgti.declaracion.dto.individual.CatalogoDTO((JsonObject)member.getValue()));
          }
          break;
        case "tipoBeneficioOtro":
          if (member.getValue() instanceof String) {
            obj.setTipoBeneficioOtro((String)member.getValue());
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

  public static void toJson(BeneficioDTO obj, JsonObject json) {
    toJson(obj, json.getMap());
  }

  public static void toJson(BeneficioDTO obj, java.util.Map<String, Object> json) {
    if (obj.getBeneficiario() != null) {
      json.put("beneficiario", obj.getBeneficiario().toJson());
    }
    if (obj.getEspecifiqueBeneficio() != null) {
      json.put("especifiqueBeneficio", obj.getEspecifiqueBeneficio());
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
    if (obj.getMontoMensualAproximado() != null) {
      json.put("montoMensualAproximado", obj.getMontoMensualAproximado().toJson());
    }
    if (obj.getOtorgante() != null) {
      json.put("otorgante", obj.getOtorgante().toJson());
    }
    json.put("registroHistorico", obj.isRegistroHistorico());
    if (obj.getSector() != null) {
      json.put("sector", obj.getSector().toJson());
    }
    if (obj.getSectorOtro() != null) {
      json.put("sectorOtro", obj.getSectorOtro());
    }
    if (obj.getTipoBeneficio() != null) {
      json.put("tipoBeneficio", obj.getTipoBeneficio().toJson());
    }
    if (obj.getTipoBeneficioOtro() != null) {
      json.put("tipoBeneficioOtro", obj.getTipoBeneficioOtro());
    }
    if (obj.getTipoOperacion() != null) {
      json.put("tipoOperacion", obj.getTipoOperacion().name());
    }
    json.put("verificar", obj.isVerificar());
  }
}

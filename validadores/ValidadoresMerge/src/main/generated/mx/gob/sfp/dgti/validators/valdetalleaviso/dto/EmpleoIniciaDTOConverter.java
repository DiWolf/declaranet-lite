package mx.gob.sfp.dgti.validators.valdetalleaviso.dto;

import io.vertx.core.json.JsonObject;
import io.vertx.core.json.JsonArray;
import java.time.Instant;
import java.time.format.DateTimeFormatter;

/**
 * Converter for {@link mx.gob.sfp.dgti.validators.valdetalleaviso.dto.EmpleoIniciaDTO}.
 * NOTE: This class has been automatically generated from the {@link mx.gob.sfp.dgti.validators.valdetalleaviso.dto.EmpleoIniciaDTO} original class using Vert.x codegen.
 */
public class EmpleoIniciaDTOConverter {

  public static void fromJson(Iterable<java.util.Map.Entry<String, Object>> json, EmpleoIniciaDTO obj) {
    for (java.util.Map.Entry<String, Object> member : json) {
      switch (member.getKey()) {
        case "areaAdscripcion":
          if (member.getValue() instanceof String) {
            obj.setAreaAdscripcion((String)member.getValue());
          }
          break;
        case "contratadoPorHonorarios":
          if (member.getValue() instanceof Boolean) {
            obj.setContratadoPorHonorarios((Boolean)member.getValue());
          }
          break;
        case "domicilio":
          if (member.getValue() instanceof JsonObject) {
            obj.setDomicilio(new mx.gob.sfp.dgti.declaracion.dto.general.DomicilioDTO((JsonObject)member.getValue()));
          }
          break;
        case "empleoCargoComision":
          if (member.getValue() instanceof String) {
            obj.setEmpleoCargoComision((String)member.getValue());
          }
          break;
        case "ente":
          if (member.getValue() instanceof JsonObject) {
            obj.setEnte(new mx.gob.sfp.dgti.declaracion.dto.general.EnteReceptorDTO((JsonObject)member.getValue()));
          }
          break;
        case "fechaInicioEncargo":
          if (member.getValue() instanceof String) {
            obj.setFechaInicioEncargo((String)member.getValue());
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
        case "nivelEmpleoCargoComision":
          if (member.getValue() instanceof String) {
            obj.setNivelEmpleoCargoComision((String)member.getValue());
          }
          break;
        case "nivelJerarquico":
          if (member.getValue() instanceof JsonObject) {
            obj.setNivelJerarquico(new mx.gob.sfp.dgti.declaracion.dto.individual.CatalogoUnoFkDTO((JsonObject)member.getValue()));
          }
          break;
        case "registroHistorico":
          if (member.getValue() instanceof Boolean) {
            obj.setRegistroHistorico((Boolean)member.getValue());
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

  public static void toJson(EmpleoIniciaDTO obj, JsonObject json) {
    toJson(obj, json.getMap());
  }

  public static void toJson(EmpleoIniciaDTO obj, java.util.Map<String, Object> json) {
    if (obj.getAreaAdscripcion() != null) {
      json.put("areaAdscripcion", obj.getAreaAdscripcion());
    }
    if (obj.getContratadoPorHonorarios() != null) {
      json.put("contratadoPorHonorarios", obj.getContratadoPorHonorarios());
    }
    if (obj.getDomicilio() != null) {
      json.put("domicilio", obj.getDomicilio().toJson());
    }
    if (obj.getEmpleoCargoComision() != null) {
      json.put("empleoCargoComision", obj.getEmpleoCargoComision());
    }
    if (obj.getEnte() != null) {
      json.put("ente", obj.getEnte().toJson());
    }
    if (obj.getFechaInicioEncargo() != null) {
      json.put("fechaInicioEncargo", obj.getFechaInicioEncargo());
    }
    if (obj.getId() != null) {
      json.put("id", obj.getId());
    }
    if (obj.getIdPosicionVista() != null) {
      json.put("idPosicionVista", obj.getIdPosicionVista());
    }
    if (obj.getNivelEmpleoCargoComision() != null) {
      json.put("nivelEmpleoCargoComision", obj.getNivelEmpleoCargoComision());
    }
    if (obj.getNivelJerarquico() != null) {
      json.put("nivelJerarquico", obj.getNivelJerarquico().toJson());
    }
    json.put("registroHistorico", obj.isRegistroHistorico());
    if (obj.getTipoOperacion() != null) {
      json.put("tipoOperacion", obj.getTipoOperacion().name());
    }
    json.put("verificar", obj.isVerificar());
  }
}

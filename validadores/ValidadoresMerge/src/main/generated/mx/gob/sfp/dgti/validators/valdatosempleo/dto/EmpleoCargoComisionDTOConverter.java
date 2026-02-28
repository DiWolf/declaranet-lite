package mx.gob.sfp.dgti.validators.valdatosempleo.dto;

import io.vertx.core.json.JsonObject;
import io.vertx.core.json.JsonArray;
import java.time.Instant;
import java.time.format.DateTimeFormatter;

/**
 * Converter for {@link mx.gob.sfp.dgti.validators.valdatosempleo.dto.EmpleoCargoComisionDTO}.
 * NOTE: This class has been automatically generated from the {@link mx.gob.sfp.dgti.validators.valdatosempleo.dto.EmpleoCargoComisionDTO} original class using Vert.x codegen.
 */
public class EmpleoCargoComisionDTOConverter {

  public static void fromJson(Iterable<java.util.Map.Entry<String, Object>> json, EmpleoCargoComisionDTO obj) {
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
        case "fechaEncargo":
          if (member.getValue() instanceof String) {
            obj.setFechaEncargo((String)member.getValue());
          }
          break;
        case "funcionPrincipal":
          if (member.getValue() instanceof String) {
            obj.setFuncionPrincipal((String)member.getValue());
          }
          break;
        case "id":
          if (member.getValue() instanceof String) {
            obj.setId((String)member.getValue());
          }
          break;
        case "idMovimiento":
          if (member.getValue() instanceof String) {
            obj.setIdMovimiento((String)member.getValue());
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
        case "remuneracionNeta":
          if (member.getValue() instanceof JsonObject) {
            obj.setRemuneracionNeta(new mx.gob.sfp.dgti.declaracion.dto.individual.MontoMonedaDTO((JsonObject)member.getValue()));
          }
          break;
        case "telefonoOficina":
          if (member.getValue() instanceof JsonObject) {
            obj.setTelefonoOficina(new mx.gob.sfp.dgti.declaracion.dto.individual.TelefonoOficinaDTO((JsonObject)member.getValue()));
          }
          break;
        case "tipoOperacion":
          if (member.getValue() instanceof String) {
            obj.setTipoOperacion(mx.gob.sfp.dgti.declaracion.enums.catalogos.EnumTipoOperacion.valueOf((String)member.getValue()));
          }
          break;
        case "tipoRemuneracion":
          if (member.getValue() instanceof String) {
            obj.setTipoRemuneracion(mx.gob.sfp.dgti.declaracion.enums.catalogos.EnumTipoRemuneracion.valueOf((String)member.getValue()));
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

  public static void toJson(EmpleoCargoComisionDTO obj, JsonObject json) {
    toJson(obj, json.getMap());
  }

  public static void toJson(EmpleoCargoComisionDTO obj, java.util.Map<String, Object> json) {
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
    if (obj.getFechaEncargo() != null) {
      json.put("fechaEncargo", obj.getFechaEncargo());
    }
    if (obj.getFuncionPrincipal() != null) {
      json.put("funcionPrincipal", obj.getFuncionPrincipal());
    }
    if (obj.getId() != null) {
      json.put("id", obj.getId());
    }
    if (obj.getIdMovimiento() != null) {
      json.put("idMovimiento", obj.getIdMovimiento());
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
    if (obj.getRemuneracionNeta() != null) {
      json.put("remuneracionNeta", obj.getRemuneracionNeta().toJson());
    }
    if (obj.getTelefonoOficina() != null) {
      json.put("telefonoOficina", obj.getTelefonoOficina().toJson());
    }
    if (obj.getTipoOperacion() != null) {
      json.put("tipoOperacion", obj.getTipoOperacion().name());
    }
    if (obj.getTipoRemuneracion() != null) {
      json.put("tipoRemuneracion", obj.getTipoRemuneracion().name());
    }
    json.put("verificar", obj.isVerificar());
  }
}

package mx.gob.sfp.dgti.validators.valdatoscurriculares.dto;

import io.vertx.core.json.JsonObject;
import io.vertx.core.json.JsonArray;
import java.time.Instant;
import java.time.format.DateTimeFormatter;

/**
 * Converter for {@link mx.gob.sfp.dgti.validators.valdatoscurriculares.dto.DatoCurricularDTO}.
 * NOTE: This class has been automatically generated from the {@link mx.gob.sfp.dgti.validators.valdatoscurriculares.dto.DatoCurricularDTO} original class using Vert.x codegen.
 */
public class DatoCurricularDTOConverter {

  public static void fromJson(Iterable<java.util.Map.Entry<String, Object>> json, DatoCurricularDTO obj) {
    for (java.util.Map.Entry<String, Object> member : json) {
      switch (member.getKey()) {
        case "carreraAreaConocimiento":
          if (member.getValue() instanceof String) {
            obj.setCarreraAreaConocimiento((String)member.getValue());
          }
          break;
        case "documentoObtenido":
          if (member.getValue() instanceof JsonObject) {
            obj.setDocumentoObtenido(new mx.gob.sfp.dgti.validators.valdatoscurriculares.dto.DocumentoObtenidoDTO((JsonObject)member.getValue()));
          }
          break;
        case "estatus":
          if (member.getValue() instanceof String) {
            obj.setEstatus(mx.gob.sfp.dgti.declaracion.enums.catalogos.EnumEstatusEscolaridad.valueOf((String)member.getValue()));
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
        case "institucionEducativa":
          if (member.getValue() instanceof String) {
            obj.setInstitucionEducativa((String)member.getValue());
          }
          break;
        case "nivel":
          if (member.getValue() instanceof JsonObject) {
            obj.setNivel(new mx.gob.sfp.dgti.declaracion.dto.individual.CatalogoDTO((JsonObject)member.getValue()));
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

  public static void toJson(DatoCurricularDTO obj, JsonObject json) {
    toJson(obj, json.getMap());
  }

  public static void toJson(DatoCurricularDTO obj, java.util.Map<String, Object> json) {
    if (obj.getCarreraAreaConocimiento() != null) {
      json.put("carreraAreaConocimiento", obj.getCarreraAreaConocimiento());
    }
    if (obj.getDocumentoObtenido() != null) {
      json.put("documentoObtenido", obj.getDocumentoObtenido().toJson());
    }
    if (obj.getEstatus() != null) {
      json.put("estatus", obj.getEstatus().name());
    }
    if (obj.getId() != null) {
      json.put("id", obj.getId());
    }
    if (obj.getIdPosicionVista() != null) {
      json.put("idPosicionVista", obj.getIdPosicionVista());
    }
    if (obj.getInstitucionEducativa() != null) {
      json.put("institucionEducativa", obj.getInstitucionEducativa());
    }
    if (obj.getNivel() != null) {
      json.put("nivel", obj.getNivel().toJson());
    }
    json.put("registroHistorico", obj.isRegistroHistorico());
    if (obj.getTipoOperacion() != null) {
      json.put("tipoOperacion", obj.getTipoOperacion().name());
    }
    if (obj.getUbicacion() != null) {
      json.put("ubicacion", obj.getUbicacion().name());
    }
    json.put("verificar", obj.isVerificar());
  }
}

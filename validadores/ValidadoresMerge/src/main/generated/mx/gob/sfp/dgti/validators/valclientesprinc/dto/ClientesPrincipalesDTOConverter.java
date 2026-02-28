package mx.gob.sfp.dgti.validators.valclientesprinc.dto;

import io.vertx.core.json.JsonObject;
import io.vertx.core.json.JsonArray;
import java.time.Instant;
import java.time.format.DateTimeFormatter;

/**
 * Converter for {@link mx.gob.sfp.dgti.validators.valclientesprinc.dto.ClientesPrincipalesDTO}.
 * NOTE: This class has been automatically generated from the {@link mx.gob.sfp.dgti.validators.valclientesprinc.dto.ClientesPrincipalesDTO} original class using Vert.x codegen.
 */
public class ClientesPrincipalesDTOConverter {

  public static void fromJson(Iterable<java.util.Map.Entry<String, Object>> json, ClientesPrincipalesDTO obj) {
    for (java.util.Map.Entry<String, Object> member : json) {
      switch (member.getKey()) {
        case "aclaracionesObservaciones":
          if (member.getValue() instanceof String) {
            obj.setAclaracionesObservaciones((String)member.getValue());
          }
          break;
        case "clientes":
          if (member.getValue() instanceof JsonArray) {
            java.util.ArrayList<mx.gob.sfp.dgti.validators.valclientesprinc.dto.ClienteDTO> list =  new java.util.ArrayList<>();
            ((Iterable<Object>)member.getValue()).forEach( item -> {
              if (item instanceof JsonObject)
                list.add(new mx.gob.sfp.dgti.validators.valclientesprinc.dto.ClienteDTO((JsonObject)item));
            });
            obj.setClientes(list);
          }
          break;
        case "encabezado":
          if (member.getValue() instanceof JsonObject) {
            obj.setEncabezado(new mx.gob.sfp.dgti.declaracion.dto.base.EncabezadoDTO((JsonObject)member.getValue()));
          }
          break;
        case "realizaActividadLucrativa":
          if (member.getValue() instanceof Boolean) {
            obj.setRealizaActividadLucrativa((Boolean)member.getValue());
          }
          break;
      }
    }
  }

  public static void toJson(ClientesPrincipalesDTO obj, JsonObject json) {
    toJson(obj, json.getMap());
  }

  public static void toJson(ClientesPrincipalesDTO obj, java.util.Map<String, Object> json) {
    if (obj.getAclaracionesObservaciones() != null) {
      json.put("aclaracionesObservaciones", obj.getAclaracionesObservaciones());
    }
    if (obj.getClientes() != null) {
      JsonArray array = new JsonArray();
      obj.getClientes().forEach(item -> array.add(item.toJson()));
      json.put("clientes", array);
    }
    if (obj.getEncabezado() != null) {
      json.put("encabezado", obj.getEncabezado().toJson());
    }
    json.put("realizaActividadLucrativa", obj.isRealizaActividadLucrativa());
  }
}

/* 
 * Sistema Propiedad de la Secretaría de la Función Pública DGTI
 * MailSenderSFP"oservicio que expone métodos de envío de 
 * correo electronicos de un emisor especificado a otra 
 * cuenta de receptor especificada.
 * 
 * desarrolado por: cgarias@funcionpublica.gob.mx
 */
package mx.gob.sfp.dgti.mailsender.resolvers;

import com.coxautodev.graphql.tools.GraphQLRootResolver;
import mx.gob.sfp.dgti.mailsender.response.Respuesta;

/**
 * Clase que permite realizar consultas de los mails.
 * 
 * @author cgarias
 * @since 30/04/2019
 */
public class Query implements GraphQLRootResolver{

    /**
     * Constructor principal de la clase.
     */
    public Query() {        
    }

    /**
     * Método definido para consultar.
     * 
     * @return String respuesta de  la consulta.
     */        
    public String  mailSends() {
        return "mails";
    }
    /**
     * Método definido para consultar.
     * 
     * @return Respuesta  objeto respuesta de  la consulta.
     */
    public Respuesta  mailSendsObjResp() {
        return new Respuesta("mails");
    }
}
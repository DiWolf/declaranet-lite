package mx.gob.sfp.dgti.persistence.impl;

import io.vertx.core.AsyncResult;
import static mx.gob.sfp.dgti.util.Constantes.ACCESO;
import static mx.gob.sfp.dgti.util.Constantes.IP_DOMINIO_FRONT;
import static mx.gob.sfp.dgti.util.Constantes.IP_DOMINIO_IDENTIDAD;
import static mx.gob.sfp.dgti.util.Constantes.LOGIN_APLICACION;
import static mx.gob.sfp.dgti.util.Constantes.LOGIN_USUARIO;
import static mx.gob.sfp.dgti.util.Constantes.NO_EXISTE;
import static mx.gob.sfp.dgti.util.Constantes.TOKEN_BEARER_KEY;
import static mx.gob.sfp.dgti.util.Constantes.VINCULACION;

import java.util.Date;
import java.util.List;

import io.vertx.core.Future;
import io.vertx.core.Handler;
import io.vertx.core.Vertx;
import io.vertx.core.json.JsonObject;
import io.vertx.core.logging.Logger;
import io.vertx.core.logging.LoggerFactory;
import io.vertx.core.Promise;
import io.vertx.pgclient.PgConnectOptions;
import io.vertx.pgclient.PgPool;
import io.vertx.sqlclient.PoolOptions;
import io.vertx.sqlclient.Row;
import io.vertx.sqlclient.RowSet;
import io.vertx.sqlclient.Tuple;
import java.util.ArrayList;
import io.vertx.core.json.JsonArray;
import mx.gob.sfp.dgti.entity.AplicacionEO;
import mx.gob.sfp.dgti.entity.BitacoraEO;
import mx.gob.sfp.dgti.entity.ConfirmacionEO;
import mx.gob.sfp.dgti.entity.TransaccionEO;
import mx.gob.sfp.dgti.entity.UsuarioEO;
import mx.gob.sfp.dgti.entity.VinculacionUAEO;
import mx.gob.sfp.dgti.helper.AutenticacionHelper;
import mx.gob.sfp.dgti.helper.ValidacionHelper;
import mx.gob.sfp.dgti.persistence.DatabaseService;
import static mx.gob.sfp.dgti.util.Constantes.LOCALIZADO;
import static mx.gob.sfp.dgti.util.Constantes.NO_LOCALIZADO;

/**
 * Implementacion de DatabaseService
 *
 * @author Miriam Sanchez Sanchez programador07
 * @since 20/03/2019
 */
public class DatabaseServiceImpl implements DatabaseService {

    private static final Logger LOGGER = LoggerFactory.getLogger(DatabaseServiceImpl.class);
    private static final String DOMINIO_FRONT = System.getenv(IP_DOMINIO_FRONT) != null ? System.getenv(IP_DOMINIO_FRONT) : AutenticacionHelper.obtenerPropiedad("ip.dominio.front");
    private static final String DOMINIO_IDENTIDAD = System.getenv(IP_DOMINIO_IDENTIDAD) != null ? System.getenv(IP_DOMINIO_IDENTIDAD) : AutenticacionHelper.obtenerPropiedad("ip.dominio.front");
    private static final Integer PROCESO_ACTIVAR_USUARIO = 0;
    private PgPool pool;

    /**
     * Constructor sin parámetros
     */
    public DatabaseServiceImpl() {
        // Constructor
    }

    /**
     * Constructor con parámetros
     *
     * @param vertx
     * @param configuracion para la conexión a la BD
     */
    public DatabaseServiceImpl(Vertx vertx, JsonObject configuracion) {
        PgConnectOptions connectOptions = new PgConnectOptions()
                .setHost(configuracion.getString("host"))
                .setPort(configuracion.getInteger("port", 5432))
                .setDatabase(configuracion.getString("database"))
                .setUser(configuracion.getString("username"))
                .setPassword(configuracion.getString("password"));
        PoolOptions poolOptions = new PoolOptions().setMaxSize(5);
        this.pool = PgPool.pool(vertx, connectOptions, poolOptions);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Future<AplicacionEO> obtenerAplicacion(String dominioCliente, Integer idAplicacion, String secretKey, boolean guardaBitacora) {
        Promise<AplicacionEO> promise = Promise.promise();
        pool.preparedQuery(toPositional(validarSqlAplicacion(dominioCliente, idAplicacion, secretKey)))
                .execute(jsonArrayToTuple(obtenerJsonAplicacion(dominioCliente, idAplicacion, secretKey)), resultado -> {
                    if (resultado.succeeded()) {
                        List<JsonObject> registros = rowsToList(resultado.result());
                        if (registros.isEmpty()) {
                            promise.fail(NO_EXISTE);
                        } else {
                            if (guardaBitacora) {
                                this.guardarBitacora(idAplicacion, new Date(), null, LOGIN_APLICACION);
                            }
                            promise.complete(new AplicacionEO(registros.get(0)));
                        }
                    } else {
                        LOGGER.error("Error al ObtenerAplicacion: " + idAplicacion + "-" + secretKey + resultado.cause().getMessage());
                        promise.fail(resultado.cause());
                    }
                });
        return promise.future();

    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Future<UsuarioEO> obtenerUsuario(String curp) {
        Promise<UsuarioEO> promise = Promise.promise();
        if (!ValidacionHelper.isNull(curp)) {
            pool.preparedQuery(toPositional(AutenticacionHelper.obtenerPropiedad("query_get_usuario"))).execute(jsonArrayToTuple(new JsonArray().add(curp)), resultado -> {
                if (resultado.succeeded()) {
                    List<JsonObject> registros = rowsToList(resultado.result());
                    if (!registros.isEmpty()) {
                        promise.complete(new UsuarioEO(registros.get(0)));
                    } else {
                        LOGGER.error("obtenerUsuario No existe: " + curp);
                        promise.fail(NO_EXISTE);
                    }
                } else {
                    LOGGER.error("Error al obtenerUsuario " + curp + resultado.cause().getMessage());
                    promise.fail(resultado.cause());
                }
            });
        } else {
            LOGGER.error("Parametros no validos" + curp);
            promise.fail(NO_EXISTE);
        }
        return promise.future();
    }
    
    /**
     * {@inheritDoc}
     */
    @Override
    public DatabaseService consultaDatosTelByIdUsr(String curp, Handler<AsyncResult<JsonObject>> resultado){
        pool.preparedQuery(toPositional(AutenticacionHelper.obtenerPropiedad("query_get_data_tele"))).execute(jsonArrayToTuple(new JsonArray().add(curp)), localizado->{
            if (localizado.succeeded()){
                if (rowsToList(localizado.result()).isEmpty()){
                    resultado.handle(Future.succeededFuture(new JsonObject()));
                }else{
                    resultado.handle(Future.succeededFuture(rowsToList(localizado.result()).get(0)));
                }
            }else{
                LOGGER.error(String.format("Erro en consultaDatosTelByIdUsr %s",localizado.cause()));
                resultado.handle(Future.failedFuture("Error de consulta de datos Tele"));
            }
        });
        return this;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Future<VinculacionUAEO> obtenerVinculacionUAEO(Integer usuarioId, Integer aplicacionId, String curp) {
        Promise<VinculacionUAEO> promise = Promise.promise();        
        pool.preparedQuery(toPositional(AutenticacionHelper.obtenerPropiedad("query_obten_vinculacion_usuario_aplicacion"))).execute(jsonArrayToTuple(new JsonArray().add(usuarioId).add(aplicacionId)), resultado -> {
            if (resultado.succeeded()) {
                List<JsonObject> registros = rowsToList(resultado.result());
                if (!registros.isEmpty()) {
                    this.guardarBitacora(aplicacionId, new Date(), curp, LOGIN_USUARIO);
                    LOGGER.info("cgac IP_VINCULACION_USUARIO_APLICACION " + registros.get(0));
                    promise.complete(new VinculacionUAEO(registros.get(0)));
                } else {
                    LOGGER.error("No hay vinculacion " + usuarioId + "-" + aplicacionId + "-" + curp);
                    promise.fail(NO_EXISTE);
                }
            } else {
                LOGGER.error("Error en obtenerVinculacionUAEO " + usuarioId + "-" + aplicacionId + "-" + curp + resultado.cause().getMessage());
                promise.fail(resultado.cause());
            }
        });
        return promise.future();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Future<VinculacionUAEO> guardarVinculacionUAEO(Integer idAplicacion, String fecha, Integer activo, String curp) {
        Promise<VinculacionUAEO> promise = Promise.promise();
        StringBuilder sql = new StringBuilder();
        sql.append("INSERT INTO IP_VINCULACION_USUARIO_APLICACION (id_usuario, id_aplicacion, fecha_vinculacion, activo_logico_vinculacion) ")
                .append(" SELECT id_usuario, ?, ?, ? ")
                .append(" FROM IP_USUARIO ")
                .append(" WHERE curp = ?");

        pool.preparedQuery(toPositional(sql.toString())).execute(jsonArrayToTuple(new JsonArray().add(idAplicacion).add(fecha).add(activo).add(curp)), resultado -> {
            if (resultado.failed()) {
                LOGGER.error("Error guardarVinculacionUAEO " + idAplicacion + "-" + curp + resultado.cause().getMessage());
                promise.fail(resultado.cause());
            } else {
                this.guardarBitacora(idAplicacion, ValidacionHelper.convertStringToDate(fecha), curp, VINCULACION);
                this.guardarBitacora(idAplicacion, ValidacionHelper.convertStringToDate(fecha), curp, LOGIN_USUARIO);
                promise.complete(new VinculacionUAEO());
            }
        }
        );
        return promise.future();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Future<TransaccionEO> guardarTransaccion(String sha, String base64, String token, Integer clienteId, String fecha, String curp, Integer idUsuario) {
        Promise<TransaccionEO> promise = Promise.promise();
        StringBuilder sql = new StringBuilder();
        sql.append("INSERT INTO IP_TRANSACCION (codigo_sha, codigo_base64, codigo_token, id_aplicacion, fecha, curp, id_usuario) ")
                .append(" VALUES (?,?,?,?,?,?,?)");

        pool.preparedQuery(toPositional(sql.toString())).execute(jsonArrayToTuple(new JsonArray().add(sha).add(base64).add(token).add(clienteId).add(fecha).add(curp).add(idUsuario)),
                resultado -> {
                    if (resultado.failed()) {
                        LOGGER.error("Error guardarTransaccion " + clienteId + "-" + curp + resultado.cause().getMessage());
                        promise.fail(resultado.cause());
                    } else {
                        promise.complete(new TransaccionEO());
                    }
                }
        );
        return promise.future();
    }

    /**
     * {@inheritDoc}
     */
    public Future<ConfirmacionEO> guardarConfirmacion(Integer idUsuario, String token) {
        Promise<ConfirmacionEO> promise = Promise.promise();
        StringBuilder sql = new StringBuilder();
        sql.append("INSERT INTO IP_CONFIRMACION (id_usuario, fecha, token, proceso) VALUES (?,now(),?,?) RETURNING id_confirmacion \"idConfirmacion\", id_usuario \"idUsuario\", fecha, token ");

        pool.preparedQuery(toPositional(sql.toString())).execute(jsonArrayToTuple(new JsonArray().add(idUsuario).add(token).add(PROCESO_ACTIVAR_USUARIO)),
                resultado -> {
                    if (resultado.failed()) {
                        LOGGER.error("Error guardarConfirmacion " + idUsuario + "-" + token + resultado.cause());
                        promise.fail(resultado.cause());
                    } else {
                        RowSet<Row> result = resultado.result();
                        promise.complete(new ConfirmacionEO(rowsToList(result).get(0)));
                    }
                }
        );
        return promise.future();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Future<TransaccionEO> obtenerTransaccion(String transaccionSha, String token) {
        String tokenR = token.replace(TOKEN_BEARER_KEY, "");
        Promise<TransaccionEO> promise = Promise.promise();
        StringBuilder sql = new StringBuilder();
        sql.append("SELECT id_transaccion as \"idTransaccion\", codigo_sha as \"codigoSha\", codigo_base64 as \"codigoBase64\", ")
            .append("codigo_token as \"codigoToken\", id_aplicacion as \"idAplicacion\", fecha, curp, id_usuario \"idUsuario\" ")
            .append("FROM IP_TRANSACCION ")
            .append("WHERE codigo_sha = ? AND codigo_token = ?")
            .append(" limit 1 ");

        pool.preparedQuery(toPositional(sql.toString())).execute(jsonArrayToTuple(new JsonArray().add(transaccionSha).add(tokenR)), resultado -> {
            if (resultado.succeeded()) {
                List<JsonObject> registros = rowsToList(resultado.result());
                if (!registros.isEmpty()) {
                    JsonObject row = registros.get(0);
                        this.guardarBitacora(Integer.parseInt(row.getValue("idAplicacion").toString()), new Date(), row.getValue("curp").toString(), ACCESO);
                        promise.complete(new TransaccionEO(row));
                }else{
                    LOGGER.error("Sin transaccion " + transaccionSha + " - token - " + token);
                    promise.fail(NO_EXISTE);
                }
            } else {
                LOGGER.error("Error obtenerTransaccion " + transaccionSha + "-" + token + " ERROR" + resultado.cause());
                promise.fail(resultado.cause());
            }
        });
        return promise.future();
    }

    /**
     * Metodo para guardar en bitacora
     *
     */
    private Future<BitacoraEO> guardarBitacora(Integer idAplicacion, Date fecha, String curp, Integer accion) {
        Promise<BitacoraEO> promise = Promise.promise();
        pool.preparedQuery(toPositional(validarSqlBitacora(idAplicacion, curp)))
                .execute(jsonArrayToTuple(obtenerJsonBitacora(idAplicacion, fecha, curp, accion)), resultado -> {
                    if (resultado.failed()) {
                        LOGGER.error("Fallo guardarBitacora " + idAplicacion + "-" + curp + "-" + accion);
                        promise.fail(resultado.cause());
                    } else {
                        promise.complete(new BitacoraEO());
                    }
                });
        return promise.future();
    }

    /**
     * Función para construir el query de la tabla BITACORA
     *
     * @param idAplicacion id de la aplicación cliente
     * @param fecha en que se hizo la petición
     * @param curp del usuario
     * @param accion a realizar
     * @return String cadena que se generó para el query
     */
    private String validarSqlBitacora(Integer idAplicacion, String curp) {
        StringBuilder sql = new StringBuilder();
        sql.append("INSERT INTO IP_BITACORA (");
        StringBuilder parametros = new StringBuilder();

        if (ValidacionHelper.isNotNull(idAplicacion)) {
            sql.append("id_aplicacion,");
            parametros.append(" ?, ");
        }
        if (ValidacionHelper.isNotNull(curp)) {
            sql.append("curp,");
            parametros.append(" ?, ");
        }
        sql.append("accion,");
        sql.append(" fecha ");
        sql.append(") VALUES (").append(parametros).append(" ?,?)");

        return sql.toString();
    }

    /**
     * Metodo para construir el query de la tabla aplicacion
     *
     * @param dominio de la aplicación
     * @param idAplicacion cliente
     * @param secretKey de la aplicacion cliente
     * @return String cadena con el query generado
     */
    private String validarSqlAplicacion(String dominioCliente, Integer idAplicacion, String secretKey) {
        StringBuilder sql = new StringBuilder();
        sql.append("SELECT id_aplicacion as \"idAplicacion\", nombre, secretkey, url, dominio, obligatorio_curp_valida as \"obligatorioCurpValida\", iss, minutos ")
                .append("FROM IP_APLICACION WHERE 1=1 ");

        if ((!DOMINIO_FRONT.equals(dominioCliente) && !DOMINIO_IDENTIDAD.equals(dominioCliente)) && ValidacionHelper.isNotNull(dominioCliente)) {
            sql.append(" AND dominio = ? ");
        }
        if (ValidacionHelper.isNotNull(idAplicacion)) {
            sql.append(" AND id_aplicacion = ? ");
        }
        if (ValidacionHelper.isNotNull(secretKey)) {
            sql.append(" AND secretkey = ?");
        }
        sql.append(" limit 1 ");
        return sql.toString();
    }

    /**
     * Metodo para obtener el json de parametros para el query de la tabla
     * aplicacion
     *
     * @param dominio de la aplicación cliente
     * @param idAplicacion cliente
     * @param secretKey de la aplicacion cliente
     * @return JsonArray generado que contiene los parámetros para la consulta
     */
    private JsonArray obtenerJsonAplicacion(String dominioCliente, Integer idAplicacion, String secretKey) {
        JsonArray json = new JsonArray();
        if ((!DOMINIO_FRONT.equals(dominioCliente) && !DOMINIO_IDENTIDAD.equals(dominioCliente)) && ValidacionHelper.isNotNull(dominioCliente)) {
            json.add(dominioCliente);
        }
        if (ValidacionHelper.isNotNull(idAplicacion)) {
            json.add(idAplicacion);
        }
        if (ValidacionHelper.isNotNull(secretKey)) {
            json.add(secretKey);
        }
        return json;
    }

    /**
     * Metodo para obtener el json de parametros para el query de la tabla
     * bitacora
     *
     * @param curp del usuario
     * @param password del usuario
     * @return JsonArray con los parámetros para la consulta
     */
    private JsonArray obtenerJsonBitacora(Integer idAplicacion, Date fecha, String curp, Integer accion) {
        JsonArray json = new JsonArray();
        if (ValidacionHelper.isNotNull(idAplicacion)) {
            json.add(idAplicacion);
        }
        if (ValidacionHelper.isNotNull(curp)) {
            json.add(curp);
        }
        json.add(accion);
        json.add(ValidacionHelper.getFechaFormatoISO8601(fecha));
        return json;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Future<ConfirmacionEO> obtenerConfirmacion(String curp, String token) {
        String tokenR = token.replace(TOKEN_BEARER_KEY, "");
        Promise<ConfirmacionEO> promise = Promise.promise();
        StringBuilder sql = new StringBuilder();
        sql.append("SELECT ipc.id_confirmacion \"idConfirmacion\", ipc.id_usuario \"idUsuario\", ipc.fecha, ipc.token ")
                .append(" FROM IP_CONFIRMACION ipc inner join IP_USUARIO ipu on IPU.id_usuario = ipc.id_usuario")
                .append(" WHERE ipu.curp = ? and ipc.proceso = ? and ipc.token = ?")
                .append(" limit 1");

        pool.preparedQuery(toPositional(sql.toString())).execute(jsonArrayToTuple(new JsonArray().add(curp).add(PROCESO_ACTIVAR_USUARIO).add(tokenR)), resultado -> {
            if (resultado.succeeded()) {
                List<JsonObject> registros = rowsToList(resultado.result());
                if (!registros.isEmpty()) {
                    promise.complete(new ConfirmacionEO(registros.get(0)));
                } else {
                    LOGGER.error("Sin datos obtenerConfirmacion: " + curp + "-" + token);
                    promise.fail(NO_EXISTE);
                }
            } else {
                LOGGER.error("Error obtenerConfirmacion: " + curp + "-" + token + resultado.cause().getMessage());
                promise.fail(resultado.cause());
            }
        });
        return promise.future();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Future<Void> activarUsuarioCodigoConfirmacion(Integer idUsuario, String idConfirmacion) {
        Promise<Void> promise = Promise.promise();
        String sql = "UPDATE IP_USUARIO SET activo = 1 WHERE id_usuario = ?";
        pool.preparedQuery(toPositional(sql)).execute(jsonArrayToTuple(new JsonArray().add(idUsuario)), resultado -> {
            if (resultado.succeeded()) {
                promise.complete();
            } else {
                LOGGER.error("Error activarUsuarioCodigoConfirmacion: " + idUsuario + "-" + idConfirmacion + resultado.cause().getMessage());
                promise.fail(resultado.cause());
            }
        });
        return promise.future();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Future<Void> activarUsuarioPorEnlace(Integer idUsuario, Integer idConfirmacion) {
        Promise<Void> promise = Promise.promise();
        String sql = "UPDATE IP_USUARIO SET activo = 1 WHERE id_usuario = ?";

        pool.preparedQuery(toPositional(sql)).execute(jsonArrayToTuple(new JsonArray().add(idUsuario)), resultado -> {
            if (resultado.succeeded()) {
                promise.complete();
                this.eliminarConfirmacion(idConfirmacion);
            } else {
                LOGGER.error("Error activarUsuarioPorEnlace: " + idUsuario + "-" + idConfirmacion + resultado.cause().getMessage());
                promise.fail(resultado.cause());
            }
        });
        return promise.future();
    }

    /**
     * {@inheritDoc}
     */
    public Future<Void> eliminarConfirmacion(Integer idConfirmacion) {
        Promise<Void> promise = Promise.promise();
        pool.preparedQuery(toPositional("DELETE FROM IP_CONFIRMACION WHERE id_confirmacion = ?")).execute(jsonArrayToTuple(new JsonArray().add(idConfirmacion)), result -> {
                    if (result.succeeded()) {
                        promise.complete();
                    } else {
                        LOGGER.error("Error eliminarConfirmacion " + idConfirmacion + result.cause().getMessage());
                        promise.fail(result.cause());
                    }
                });
        return promise.future();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Future<Void> modificarUsuario(UsuarioEO usuario) {
        LOGGER.info("Modificar validado_renapo::: " + usuario.getIdUsuario() + usuario.getValidadoRenapo());
        Promise<Void> promise = Promise.promise();
        String sql = "UPDATE ip_usuario SET validado_renapo = ? WHERE id_usuario = ?";

        pool.preparedQuery(toPositional(sql)).execute(jsonArrayToTuple(new JsonArray().add(usuario.getValidadoRenapo()).add(usuario.getIdUsuario())), resultado -> {
            if (resultado.succeeded()) {
                promise.complete();
            } else {
                LOGGER.error("Error modificarUsuario " + usuario.toString() + resultado.cause().getMessage());
                promise.fail(resultado.cause());
            }
        });
        return promise.future();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Future<AplicacionEO> obtenerAplicacionPorId(Integer idAplicacion, String secretKey) {
        Promise<AplicacionEO> promise = Promise.promise();
        pool.preparedQuery(toPositional(validarSqlAplicacion(null, idAplicacion, secretKey))).execute(jsonArrayToTuple(obtenerJsonApp(idAplicacion, secretKey)), resultado -> {
            if (resultado.succeeded()) {
                List<JsonObject> registros = rowsToList(resultado.result());
                promise.complete(new AplicacionEO(registros.get(0)));
            } else {
                LOGGER.error("Error obtenerAplicacionPorId " + idAplicacion + "-" + secretKey + resultado.cause().getMessage());
                promise.fail(resultado.cause());
            }
        });
        return promise.future();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Future<AplicacionEO> obtenerAppPorTrans(String transaccion, String token) {
        String tokenR = token.replace(TOKEN_BEARER_KEY, "");
        Promise<AplicacionEO> promise = Promise.promise();
        StringBuilder sql = new StringBuilder();
        sql.append(" select ipa.id_aplicacion as \"idAplicacion\", ipa.iss, ipa.minutos ");
        sql.append(" from ip_aplicacion ipa inner join ip_transaccion ipt on ipa.id_aplicacion = ipt.id_aplicacion ");
        sql.append(" where ipt.codigo_sha = ? and ipt.codigo_token = ? ");
        sql.append(" limit 1 ");

        pool.preparedQuery(toPositional(sql.toString())).execute(jsonArrayToTuple(new JsonArray().add(transaccion).add(tokenR)), resultado -> {
            
            if (resultado.succeeded()) {
                List<JsonObject> res = rowsToList(resultado.result());
                if (!res.isEmpty()){
                    promise.complete(new AplicacionEO(res.get(0)));
                }else{
                    LOGGER.error("Error no se localizo para tans y tok : " + transaccion + "-" + token );
                }
            } else {
                LOGGER.error("Error obtenerAppPorTrans " + transaccion + "-" + token + " ERROR : " + resultado.cause().getMessage());
                promise.fail(resultado.cause());
            }
        });
        return promise.future();
    }

    /**
     * Metodo para obtener el json de parametros para el query de la tabla
     * aplicacion
     *
     * @param idAplicacion
     * @param secretKey
     * @return JsonArray con los parámetros para la consulta
     */
    private JsonArray obtenerJsonApp(Integer idAplicacion, String secretKey) {
        JsonArray json = new JsonArray();
        if (ValidacionHelper.isNotNull(idAplicacion)) {
            json.add(idAplicacion);
        }
        if (ValidacionHelper.isNotNull(secretKey)) {
            json.add(secretKey);
        }
        return json;
    }

    /**
     * {@inheritDoc }
     */
    @Override
    public DatabaseService guardaTokenUnSoloUSo(String token, Handler<AsyncResult<String>> respuesta) {
        String insert = "INSERT INTO ip_token_un_solo_uso(token, fecha_creacion) VALUES(?, current_timestamp)";
        pool.preparedQuery(toPositional(insert)).execute(jsonArrayToTuple(new JsonArray().add(token)), resultado -> {
            if (resultado.succeeded()) {
                respuesta.handle(Future.succeededFuture());
            } else {
                LOGGER.error("Error token un solo uso");
                respuesta.handle(Future.failedFuture(resultado.cause()));
            }
        });
        return this;
    }

    /**
     * {@inheritDoc }
     */
    @Override
    public DatabaseService validaTokenUnSoloUSo(String token, Handler<AsyncResult<String>> respuesta) {
        String update = "delete from ip_token_un_solo_uso WHERE token = ? ";
        pool.preparedQuery(toPositional(update)).execute(jsonArrayToTuple(new JsonArray().add(token)), resultado -> {
            if (resultado.succeeded()) {
                LOGGER.info(resultado.result());
                if (resultado.result().rowCount()==1){
                    respuesta.handle(Future.succeededFuture(LOCALIZADO));
                }else{
                    respuesta.handle(Future.succeededFuture(NO_LOCALIZADO));
                }
            } else {
                LOGGER.error("Error : validaTokenUnSoloUSo " + resultado.cause().getMessage());
                respuesta.handle(Future.failedFuture("ERROR al realizar Acualizado"));
            }
        });
        return this;
    }

    /**
     * {@inheritDoc }
     */
    @Override
    public void eliminaTokenUnSoloUSo() {
        String update = "DELETE from ip_token_un_solo_uso where fecha_creacion  < now()- interval '2 day' ";
        pool.preparedQuery(toPositional(update)).execute(Tuple.tuple(),resultado -> {
            if (resultado.succeeded()) {
                LOGGER.info("tokens un solo uso eliminados " + resultado.result().rowCount());
            } else {
                LOGGER.error("Error al eliminar tokens un solo uso" + resultado.cause().getMessage());
            }
        });
    }
    
    /**
     * {@inheritDoc }
     */
    @Override
    public DatabaseService creaOactualizaOtp(Integer idUsuario, String otp,Handler<AsyncResult<Boolean>> inOup){
        pool.preparedQuery(toPositional(AutenticacionHelper.obtenerPropiedad("update_otp_by_id_user"))).execute(jsonArrayToTuple(new JsonArray().add(otp).add(idUsuario)), resul->{
            if (resul.succeeded()){
                if (resul.result().rowCount() == 1){
                    inOup.handle(Future.succeededFuture());
                }else{
                    pool.preparedQuery(toPositional(AutenticacionHelper.obtenerPropiedad("insert_otp_by_id_user"))).execute(jsonArrayToTuple(new JsonArray().add(idUsuario).add(otp)), insert->{
                        if (insert.succeeded()){
                            inOup.handle(Future.succeededFuture());
                        }else{
                            LOGGER.error(String.format("Error en insert de otp %s",resul.cause()));
                            LOGGER.error(String.format("Error al realizar la insercion de otp. %s para id : %d", otp, idUsuario));
                            inOup.handle(Future.failedFuture("Error al realizar la insercion de otp"));
                        }
                    });
                }
            }else{
                LOGGER.error(String.format("Error en update de otp %s",resul.cause()));
                LOGGER.error(String.format("Error al realizar la actualziacion de otp. %s para id : %d", otp, idUsuario));
                inOup.handle(Future.failedFuture("Error al realizar la actualziacion de otp."));
            }
        });
        return this;
    }
    
    /**
     * {@inheritDoc }
     */
    @Override
    public DatabaseService validaOtp(String otp, Integer idUsuario, Handler<AsyncResult<Boolean>> validado){
        pool.preparedQuery(toPositional(AutenticacionHelper.obtenerPropiedad("delete_otp_by_id_user"))).execute(jsonArrayToTuple(new JsonArray().add(otp).add(idUsuario)), localizado->{
            if (localizado.succeeded()){
                if (localizado.result().rowCount()==1){
                    pool.preparedQuery(toPositional(AutenticacionHelper.obtenerPropiedad("update_notificacion_activo"))).execute(jsonArrayToTuple(new JsonArray().add(idUsuario)), actualizado->{
                        if (actualizado.succeeded()){
                            validado.handle(Future.succeededFuture(true));
                        }else{
                            LOGGER.error(String.format("Error al Actualizar activacion en ip_notificaciones para el usuario %d", idUsuario));
                            validado.handle(Future.failedFuture("Error al Actualizar activacion en ip_notificaciones "));
                        }
                    });
                }else{
                    validado.handle(Future.succeededFuture(false));
                }
            }else{
                LOGGER.error(String.format("Error al realizar el borrado de OTP para id_usuario %d", idUsuario));
                validado.handle(Future.failedFuture("Error al eliminar el OTP"));
            }
        });
        return this;
    }
    
    @Override
    public DatabaseService eliminaPreregistroTele(Integer idUsuario, Handler<AsyncResult<Boolean>> valida){
        pool.preparedQuery(toPositional(AutenticacionHelper.obtenerPropiedad("delete_ip_notificacion_by_curp"))).execute(jsonArrayToTuple(new JsonArray().add(idUsuario)), deleted->{
            if (deleted.succeeded()){
                if (deleted.result().rowCount() ==1){
                    valida.handle(Future.succeededFuture(true));
                }else{
                    valida.handle(Future.succeededFuture(false));
                }
            }else{
                LOGGER.error(deleted.cause());
                valida.handle(Future.failedFuture("Error al realizar la eliminación del preregistro."));
            }
        });
        return this;
    }
    // ─── Helpers para vertx-pg-client 4.x ──────────────────────────────────────

    /**
     * Convierte los '?' de un SQL a parámetros posicionales PostgreSQL ($1, $2...)
     */
    private static String toPositional(String sql) {
        StringBuilder sb = new StringBuilder();
        int idx = 1;
        for (char c : sql.toCharArray()) {
            sb.append(c == '?' ? "$" + idx++ : c);
        }
        return sb.toString();
    }

    /**
     * Convierte JsonArray a Tuple de vertx-pg-client
     */
    private static Tuple jsonArrayToTuple(io.vertx.core.json.JsonArray arr) {
        Tuple t = Tuple.tuple();
        if (arr != null) {
            for (int i = 0; i < arr.size(); i++) {
                t.addValue(arr.getValue(i));
            }
        }
        return t;
    }

    /**
     * Convierte RowSet<Row> a List<JsonObject>
     */
    private static List<JsonObject> rowsToList(RowSet<Row> rows) {
        List<JsonObject> list = new ArrayList<>();
        rows.forEach(row -> list.add(rowToJsonObject(row)));
        return list;
    }

    /**
     * Convierte Row a JsonObject usando nombre de columna (alias SQL incluido)
     */
    private static JsonObject rowToJsonObject(Row row) {
        JsonObject json = new JsonObject();
        for (int i = 0; i < row.size(); i++) {
            String col = row.getColumnName(i);
            Object val = row.getValue(i);
            if (val == null) { json.putNull(col); } else { json.put(col, val); }
        }
        return json;
    }

}
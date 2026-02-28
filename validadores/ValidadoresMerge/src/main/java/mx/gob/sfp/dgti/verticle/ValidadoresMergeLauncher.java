package mx.gob.sfp.dgti.verticle;

import io.vertx.core.AbstractVerticle;
import io.vertx.core.DeploymentOptions;
import io.vertx.core.Promise;
import io.vertx.core.json.JsonObject;
import io.vertx.core.logging.Logger;
import io.vertx.core.logging.LoggerFactory;

/**
 * Launcher for ValidadoresMerge — deploys all 25 validator verticles,
 * each on its own port, with the port injected via DeploymentOptions config.
 *
 * Port range: 8081 – 8105
 */
public class ValidadoresMergeLauncher extends AbstractVerticle {

    private static final Logger LOGGER =
            LoggerFactory.getLogger(ValidadoresMergeLauncher.class);

    private static final int INSTANCES = Integer.parseInt(
            System.getenv("VRTX_INSTANCE") != null ? System.getenv("VRTX_INSTANCE") : "1");
    private static final int WORKER_POOL = Integer.parseInt(
            System.getenv("VRTX_WKER_POOL") != null ? System.getenv("VRTX_WKER_POOL") : "20");

    /** [fully-qualified verticle class, port] */
    private static final Object[][] REGISTRY = {
        {"mx.gob.sfp.dgti.validators.valactividadanualant.verticle.Server",  8081},
        {"mx.gob.sfp.dgti.validators.valadeudospasivos.verticle.Server",     8082},
        {"mx.gob.sfp.dgti.validators.valapoyobenpub.verticle.Server",        8083},
        {"mx.gob.sfp.dgti.validators.valbenprivados.verticle.Server",        8084},
        {"mx.gob.sfp.dgti.validators.valbienesinmuebles.verticle.Server",    8085},
        {"mx.gob.sfp.dgti.validators.valbienesmuebles.verticle.Server",      8086},
        {"mx.gob.sfp.dgti.validators.valclientesprinc.verticle.Server",      8087},
        {"mx.gob.sfp.dgti.validators.valdatoscurriculares.verticle.Server",  8088},
        {"mx.gob.sfp.dgti.validators.valdatosempleo.verticle.Server",        8089},
        {"mx.gob.sfp.dgti.validators.valdatosgral.verticle.Server",          8090},
        {"mx.gob.sfp.dgti.validators.valdatospareja.verticle.Server",        8091},
        {"mx.gob.sfp.dgti.validators.valdependientesecon.verticle.Server",   8092},
        {"mx.gob.sfp.dgti.validators.valdetalleaviso.verticle.Server",       8093},
        {"mx.gob.sfp.dgti.validators.valdomiciliodecl.verticle.Server",      8094},
        {"mx.gob.sfp.dgti.validators.valexperiencialab.verticle.Server",     8095},
        {"mx.gob.sfp.dgti.validators.valfideicomisos.verticle.Server",       8096},
        {"mx.gob.sfp.dgti.validators.ValIdsDecla.verticle.Server",           8097},
        {"mx.gob.sfp.dgti.validators.valingresonetod.verticle.Server",       8098},
        {"mx.gob.sfp.dgti.validators.valinversioncb.verticle.Server",        8099},
        {"mx.gob.sfp.dgti.validators.valnotas.verticle.Server",              8100},
        {"mx.gob.sfp.dgti.validators.valparticipacionemp.verticle.Server",   8101},
        {"mx.gob.sfp.dgti.validators.valparticipacioninst.verticle.Server",  8102},
        {"mx.gob.sfp.dgti.validators.valprestamo.verticle.Server",           8103},
        {"mx.gob.sfp.dgti.validators.valrepresentacion.verticle.Server",     8104},
        {"mx.gob.sfp.dgti.validators.valvehiculos.verticle.Server",          8105},
    };

    @Override
    public void start(Promise<Void> startFuture) {
        for (Object[] entry : REGISTRY) {
            String className = (String) entry[0];
            int port = (Integer) entry[1];

            DeploymentOptions opts = new DeploymentOptions()
                    .setConfig(new JsonObject().put("port", port))
                    .setWorker(true)
                    .setInstances(INSTANCES)
                    .setWorkerPoolSize(WORKER_POOL);

            vertx.deployVerticle(className, opts, result -> {
                if (result.succeeded()) {
                    LOGGER.info("Deployed " + className + " on port " + port);
                } else {
                    LOGGER.error("Failed to deploy " + className + " on port " + port,
                            result.cause());
                }
            });
        }
        startFuture.complete();
    }
}

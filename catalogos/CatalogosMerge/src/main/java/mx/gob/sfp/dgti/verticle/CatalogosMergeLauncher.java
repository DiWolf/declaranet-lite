/**
 * @(#)CatalogosMergeLauncher.java  Phase 1 — Catalog Consolidation
 *
 * Verticle de arranque que despliega los 30 catálogos DeclaraNet en un solo JVM.
 * Cada catálogo corre como una instancia independiente de Server.java con su propia
 * tabla y puerto, inyectados vía DeploymentOptions.setConfig().
 *
 * Puertos usados: 8101 (CatAdeudo) — 8130 (CatVehiculo)
 *
 * Variables de entorno requeridas (heredadas por todas las instancias):
 *   CAT_DNET_DATABASE_HOST, CAT_DNET_DATABASE_PORT, CAT_DNET_DATABASE_NAME,
 *   CAT_DNET_DATABASE_USERNAME, CAT_DNET_DATABASE_PASSWORD,
 *   VRTX_WKER_POOL (opcional, default 4)
 */
package mx.gob.sfp.dgti.verticle;

import io.vertx.core.AbstractVerticle;
import io.vertx.core.DeploymentOptions;
import io.vertx.core.Future;
import io.vertx.core.Promise;
import io.vertx.core.json.JsonObject;
import io.vertx.core.logging.Logger;
import io.vertx.core.logging.LoggerFactory;
import mx.gob.sfp.dgti.config.CatalogoConfig;
import mx.gob.sfp.dgti.config.CatalogoConfig.CatEntry;

import java.util.ArrayList;
import java.util.List;

/**
 * Entrada principal de CatalogosMerge.
 *
 * Vert.x lo invoca como Main-Verticle mediante io.vertx.core.Launcher.
 */
public class CatalogosMergeLauncher extends AbstractVerticle {

    private static final Logger LOGGER = LoggerFactory.getLogger(CatalogosMergeLauncher.class);

    /** Nombre de variable de entorno para el pool de workers de Vert.x */
    private static final String VRTX_WKER_POOL = "VRTX_WKER_POOL";

    @Override
    public void start(Promise<Void> startFuture) throws Exception {

        LOGGER.info("=== CatalogosMerge: iniciando " + CatalogoConfig.CATALOGOS.size() + " catálogos...");

        int workerPoolSize = System.getenv(VRTX_WKER_POOL) != null
                ? Integer.parseInt(System.getenv(VRTX_WKER_POOL))
                : 4;

        List<Future<String>> deployFutures = new ArrayList<>();

        for (CatEntry entry : CatalogoConfig.CATALOGOS) {
            JsonObject cfg = new JsonObject()
                    .put("CAT_DNET_TABLE", entry.getTabla())
                    .put("http.port",      entry.getPuerto()); // Constantes.SERVER_PORT = "http.port"

            DeploymentOptions opts = new DeploymentOptions()
                    .setConfig(cfg)
                    .setInstances(1)
                    .setWorkerPoolSize(workerPoolSize);

            Future<String> depFuture = vertx.deployVerticle(
                    "mx.gob.sfp.dgti.verticle.Server", opts);
            deployFutures.add(depFuture);
        }

        Future.all(new ArrayList<>(deployFutures))
                .onSuccess(v -> {
                    LOGGER.info("=== CatalogosMerge: todos los catálogos iniciados correctamente.");
                    startFuture.complete();
                })
                .onFailure(err -> {
                    LOGGER.error("=== CatalogosMerge: error al iniciar uno o más catálogos.", err);
                    startFuture.fail(err);
                });
    }
}

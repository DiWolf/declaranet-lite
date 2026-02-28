package mx.gob.sfp.dgti.verticle;

import io.vertx.core.Future;
import io.vertx.core.Promise;
import mx.gob.sfp.dgti.decnet.VerticalConfig;

/**
 * Clase que levanta los verticles 
 * @author Miriam Sánchez Sánchez programador07
 * @since 30/10/2019
 */
public class ServerLauncher extends VerticalConfig {
											
    private static final String VERTICLE = "mx.gob.sfp.dgti.verticle.Server";

    /**
     * Constructor default
     */
    public ServerLauncher(){

    }

    /**
     * Start del verticle
     */
    @Override
    public void start(Promise<Void> startFuture) throws Exception {
            this.startDeploy(VERTICLE);
    }
}

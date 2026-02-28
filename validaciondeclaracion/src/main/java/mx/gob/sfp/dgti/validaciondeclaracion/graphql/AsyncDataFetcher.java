package mx.gob.sfp.dgti.validaciondeclaracion.graphql;

import graphql.schema.DataFetcher;
import graphql.schema.DataFetchingEnvironment;
import io.vertx.core.Promise;

import java.util.concurrent.CompletableFuture;

/**
 * Vert.x 4.x compatible AsyncDataFetcher.
 * Use Promise<T> instead of Handler<AsyncResult<T>> for Vert.x 4.
 */
public interface AsyncDataFetcher<T> extends DataFetcher<CompletableFuture<T>> {

    default public CompletableFuture<T> get(DataFetchingEnvironment environment) {
        Promise<T> promise = Promise.promise();
        getAsync(environment, promise);
        CompletableFuture<T> cf = new CompletableFuture<>();
        promise.future().onComplete(ar -> {
            if (ar.succeeded()) {
                cf.complete(ar.result());
            } else {
                cf.completeExceptionally(ar.cause());
            }
        });
        return cf;
    }

    public void getAsync(DataFetchingEnvironment environment, Promise<T> promise);
}

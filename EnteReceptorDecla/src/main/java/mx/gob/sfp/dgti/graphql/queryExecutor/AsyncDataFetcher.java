package mx.gob.sfp.dgti.graphql.queryExecutor;

import graphql.schema.DataFetcher;
import graphql.schema.DataFetchingEnvironment;
import io.vertx.core.Promise;

import java.util.concurrent.CompletableFuture;

/**
 *
 * @author programador04
 * @since 11/05/2020
 */
public interface AsyncDataFetcher<T> extends DataFetcher<CompletableFuture<T>> {

    /**
     *
     * @param environment
     * @return
     */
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

    /**
     *
     * @param environment
     * @param promise
     */
    public void getAsync(DataFetchingEnvironment environment, Promise<T> promise);
}

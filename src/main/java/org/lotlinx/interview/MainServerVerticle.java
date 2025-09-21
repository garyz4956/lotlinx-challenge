package org.lotlinx.interview;

import static org.lotlinx.interview.handlers.impl.MainVerticleHandler.getQueryParameterDouble;

import io.vertx.core.AbstractVerticle;
import io.vertx.core.Promise;
import io.vertx.core.Vertx;
import io.vertx.core.http.HttpServerResponse;
import io.vertx.core.json.Json;
import io.vertx.core.json.JsonObject;
import io.vertx.ext.web.Router;
import org.lotlinx.interview.handlers.impl.OpenWeatherHandlerImpl;
import org.lotlinx.interview.handlers.interfaces.OpenWeatherHandler;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MainServerVerticle extends AbstractVerticle {
  private static Logger log = LoggerFactory.getLogger(MainServerVerticle.class);

  @Override
  public void start(Promise<Void> startPromise) {
    // Create a Router to handle requests
    Router router = Router.router(vertx);
    OpenWeatherHandler openWeatherHandler = new OpenWeatherHandlerImpl(vertx);
    String responseString;

    // Define a route for the "/hello" endpoint
    router
        .get("/hello")
        .handler(
            routingContext -> {
              log.info("Handler received request: " + routingContext.request().path());
              HttpServerResponse response = routingContext.response();
              response.putHeader("content-type", "text/plain");
              response.end("Hello from Lotlinx!");
            });
    // Define a route for the "/getCurrentAirPollution" endpoint
    router
        .get("/getCurrentAirPollution")
        .handler(
            routingContext -> {
              log.info(
                  "Handler received request: {} with Params: {}",
                  routingContext.request().path(),
                  routingContext.request().params());
              double latitude = getQueryParameterDouble("latitude", routingContext);
              double longitude = getQueryParameterDouble("longitude", routingContext);

              try {
                openWeatherHandler
                    .GetCurrentAirPollution(latitude, longitude)
                    .onComplete(
                        ar -> {
                          if (ar.succeeded()) {
                            log.info("Received response from GetCurrentAirPollution");
                            HttpServerResponse response = routingContext.response();
                            response.putHeader("content-type", "application/json");
                            response.end(Json.encodePrettily(ar.result()));
                          } else {
                            log.error("Error while processing request", ar.cause());
                            HttpServerResponse response = routingContext.response();
                            response.setStatusCode(500);
                            response.end(
                                new JsonObject().put("error", ar.cause().getMessage()).encode());
                          }
                        });
              } catch (InterruptedException e) {
                throw new RuntimeException(e);
              }
            });

    // Create the HTTP server and attach the router
    vertx
        .createHttpServer()
        .requestHandler(router)
        .listen(8080)
        .onSuccess(
            server -> {
              log.info("HTTP server started on port 8080");
              startPromise.complete();
            })
        .onFailure(startPromise::fail);
  }

  public static void main(String[] args) {
    Vertx vertx = Vertx.vertx();
    vertx.deployVerticle(new MainServerVerticle());
    log.info("MainServerVerticle started");
  }
}

package org.lotlinx.interview.handlers.impl;

import static org.lotlinx.interview.Constants.GLOBAL_SLEEP_TIME;

import io.vertx.core.*;
import io.vertx.core.http.HttpMethod;
import io.vertx.core.json.JsonObject;
import org.lotlinx.interview.handlers.interfaces.OpenWeatherHandler;
import org.lotlinx.interview.util.WebClientHelper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class OpenWeatherHandlerImpl implements OpenWeatherHandler {
  private static Logger log = LoggerFactory.getLogger(OpenWeatherHandlerImpl.class);
  private final Vertx vertx;

  public OpenWeatherHandlerImpl(Vertx vertx) {
    this.vertx = vertx;
  }

  @Override
  public Future<JsonObject> GetCurrentAirPollution(double LAT, double LONG)
      throws InterruptedException {
    Promise<JsonObject> openWeatherResultPromise = Promise.promise();

    String host = "api.openweathermap.org";
    String url = "/data/2.5/air_pollution";
    String appId = "YOUR_APP_ID";

    JsonObject response = new JsonObject();

    MultiMap queryParams = MultiMap.caseInsensitiveMultiMap();
    queryParams.add("lat", String.valueOf(LAT));
    queryParams.add("lon", String.valueOf(LONG));
    queryParams.add("appId", "a915d8a317793b5c54fe6d96a834e33c");
    Thread.sleep(GLOBAL_SLEEP_TIME);

    Promise<JsonObject> promise = Promise.promise();
    WebClientHelper.sendHttpRequest(
        HttpMethod.GET,
        host,
        url,
        response,
        MultiMap.caseInsensitiveMultiMap(),
        queryParams,
        vertx,
        ar -> {
          if (ar.succeeded()) {
            openWeatherResultPromise.complete(ar.result());
          } else {
            openWeatherResultPromise.fail(ar.cause());
          }
        });

    return openWeatherResultPromise.future();
  }
}

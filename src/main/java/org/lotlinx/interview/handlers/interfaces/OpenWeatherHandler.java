package org.lotlinx.interview.handlers.interfaces;

import io.vertx.core.Future;
import io.vertx.core.json.JsonObject;

public interface OpenWeatherHandler {
  Future<JsonObject> GetCurrentAirPollution(double latitude, double longitude)
      throws InterruptedException;
}

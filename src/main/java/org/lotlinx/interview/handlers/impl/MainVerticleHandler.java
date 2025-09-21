package org.lotlinx.interview.handlers.impl;

import io.vertx.ext.web.RoutingContext;

public class MainVerticleHandler {
  public static String getQueryParameter(String param, RoutingContext context) {
    String paramValue = context.request().getParam(param);
    if (paramValue != null && !paramValue.isEmpty()) {
      return paramValue;
    }
    return null;
  }

  public static boolean getQueryParameterBoolean(String param, RoutingContext context) {
    String paramValue = context.request().getParam(param);
    if (paramValue != null && !paramValue.isEmpty()) {
      return Boolean.parseBoolean(paramValue);
    }
    return false;
  }

  public static int getQueryParameterInteger(String param, RoutingContext context) {
    String paramValue = context.request().getParam(param);
    if (paramValue != null && !paramValue.isEmpty()) {
      return Integer.parseInt(paramValue);
    }
    return -1;
  }

  public static double getQueryParameterDouble(String param, RoutingContext context) {
    String paramValue = context.request().getParam(param);
    if (paramValue != null && !paramValue.isEmpty()) {
      return Double.parseDouble(paramValue);
    }
    return -1.00;
  }
}

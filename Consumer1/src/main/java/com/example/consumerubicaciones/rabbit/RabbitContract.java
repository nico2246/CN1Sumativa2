package com.example.consumerubicaciones.rabbit;

public final class RabbitContract {
  private RabbitContract() {}

  public static final String EXCHANGE = "transporte.exchange";
  public static final String Q_UBICACIONES = "ubicaciones.queue";
  public static final String RK_UBICACIONES = "ubicaciones.updated";
}
package com.example.consumerhorariosjson.rabbit;

public final class RabbitContract {
  private RabbitContract() {}

  public static final String EXCHANGE = "transporte.exchange";
  public static final String Q_HORARIOS = "horarios.queue";
  public static final String RK_HORARIOS = "horarios.updated";
}

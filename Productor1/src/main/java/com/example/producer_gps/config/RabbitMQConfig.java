package com.example.producer_gps.config;

import org.springframework.amqp.core.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

  public static final String EXCHANGE = "transporte.exchange";
  public static final String RK_UBICACIONES = "ubicaciones.updated";
  public static final String Q_UBICACIONES = "ubicaciones.queue";

  @Bean
  public DirectExchange transporteExchange() {
    return new DirectExchange(EXCHANGE, true, false);
  }

  @Bean
  public Queue ubicacionesQueue() {
    return QueueBuilder.durable(Q_UBICACIONES).build();
  }

  @Bean
  public Binding ubicacionesBinding(Queue ubicacionesQueue, DirectExchange transporteExchange) {
    return BindingBuilder.bind(ubicacionesQueue).to(transporteExchange).with(RK_UBICACIONES);
  }
}

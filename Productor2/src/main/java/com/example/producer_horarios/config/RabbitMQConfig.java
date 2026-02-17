package com.example.producer_horarios.config;

import org.springframework.amqp.core.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

  public static final String EXCHANGE = "transporte.exchange";
  public static final String RK_HORARIOS = "horarios.updated";
  public static final String Q_HORARIOS = "horarios.queue";

  @Bean
  public DirectExchange transporteExchange() {
    return new DirectExchange(EXCHANGE, true, false);
  }

  @Bean
  public Queue horariosQueue() {
    return QueueBuilder.durable(Q_HORARIOS).build();
  }

  @Bean
  public Binding horariosBinding(Queue horariosQueue, DirectExchange transporteExchange) {
    return BindingBuilder.bind(horariosQueue).to(transporteExchange).with(RK_HORARIOS);
  }
}

package com.example.consumerubicaciones.rabbit;

import com.example.consumerubicaciones.rabbit.RabbitContract;
import org.springframework.amqp.core.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {

  @Bean
  public DirectExchange transporteExchange() {
    return new DirectExchange(RabbitContract.EXCHANGE, true, false);
  }

  @Bean
  public Queue ubicacionesQueue() {
    return QueueBuilder.durable(RabbitContract.Q_UBICACIONES).build();
  }

  @Bean
  public Binding ubicacionesBinding(Queue ubicacionesQueue, DirectExchange transporteExchange) {
    return BindingBuilder.bind(ubicacionesQueue).to(transporteExchange).with(RabbitContract.RK_UBICACIONES);
  }
}
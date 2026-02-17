package com.example.consumerhorariosjson.rabbit;


import com.example.consumerhorariosjson.rabbit.RabbitContract;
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
  public Queue horariosQueue() {
    return QueueBuilder.durable(RabbitContract.Q_HORARIOS).build();
  }

  @Bean
  public Binding horariosBinding(Queue horariosQueue, DirectExchange transporteExchange) {
    return BindingBuilder.bind(horariosQueue).to(transporteExchange).with(RabbitContract.RK_HORARIOS);
  }
}
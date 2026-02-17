package com.example.producer_horarios.service;

import com.example.producer_horarios.config.RabbitMQConfig;
import com.example.producer_horarios.dto.ScheduleUpdateMessage;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
public class ProductorHorariosService {

  private final RabbitTemplate rabbitTemplate;

  public ProductorHorariosService(RabbitTemplate rabbitTemplate) {
    this.rabbitTemplate = rabbitTemplate;
  }

  public void send(ScheduleUpdateMessage message) {
    rabbitTemplate.convertAndSend(RabbitMQConfig.EXCHANGE, RabbitMQConfig.RK_HORARIOS, message);
  }
}

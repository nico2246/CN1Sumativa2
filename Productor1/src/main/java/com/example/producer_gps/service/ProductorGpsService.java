package com.example.producer_gps.service;

import com.example.producer_gps.config.RabbitMQConfig;
import com.example.producer_gps.dto.GpsUpdateMessage;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
public class ProductorGpsService {

  private final RabbitTemplate rabbitTemplate;

  public ProductorGpsService(RabbitTemplate rabbitTemplate) {
    this.rabbitTemplate = rabbitTemplate;
  }

  public void send(GpsUpdateMessage message) {
    rabbitTemplate.convertAndSend(RabbitMQConfig.EXCHANGE, RabbitMQConfig.RK_UBICACIONES, message);
  }
}

package com.example.producer_horarios.controller;

import com.example.producer_horarios.dto.ScheduleUpdateMessage;
import com.example.producer_horarios.service.ProductorHorariosService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.OffsetDateTime;

@RestController
@RequestMapping("/api/horarios")
public class ProductorHorariosController {

  private final ProductorHorariosService service;

  public ProductorHorariosController(ProductorHorariosService service) {
    this.service = service;
  }

  @PostMapping("/update")
  public ResponseEntity<?> send(@RequestBody ScheduleUpdateMessage msg) {
    if (msg.getTimestamp() == null) msg.setTimestamp(OffsetDateTime.now());
    service.send(msg);
    return ResponseEntity.ok().body("{\"status\":\"sent\",\"type\":\"horarios\"}");
  }
}

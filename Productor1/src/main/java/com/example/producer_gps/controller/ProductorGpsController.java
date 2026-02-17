package com.example.producer_gps.controller;

import com.example.producer_gps.dto.GpsUpdateMessage;
import com.example.producer_gps.service.ProductorGpsService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.OffsetDateTime;

@RestController
@RequestMapping("/api/gps")
public class ProductorGpsController {

  private final ProductorGpsService service;

  public ProductorGpsController(ProductorGpsService service) {
    this.service = service;
  }

  @PostMapping("/update")
  public ResponseEntity<?> send(@RequestBody GpsUpdateMessage msg) {
    if (msg.getTimestamp() == null) msg.setTimestamp(OffsetDateTime.now());
    service.send(msg);
    return ResponseEntity.ok().body("{\"status\":\"sent\",\"type\":\"gps\"}");
  }
}

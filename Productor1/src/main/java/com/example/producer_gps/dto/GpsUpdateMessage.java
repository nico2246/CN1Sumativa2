package com.example.producer_gps.dto;

import java.time.OffsetDateTime;

public class GpsUpdateMessage {

  private Long vehiculoId;   // 🔥 ahora usamos ID real de la tabla VEHICULO
  private double lat;
  private double lon;
  private String rutaActual;
  private OffsetDateTime timestamp;

  public GpsUpdateMessage() {}

  public Long getVehiculoId() { return vehiculoId; }
  public void setVehiculoId(Long vehiculoId) { this.vehiculoId = vehiculoId; }

  public double getLat() { return lat; }
  public void setLat(double lat) { this.lat = lat; }

  public double getLon() { return lon; }
  public void setLon(double lon) { this.lon = lon; }

  public String getRutaActual() { return rutaActual; }
  public void setRutaActual(String rutaActual) { this.rutaActual = rutaActual; }

  public OffsetDateTime getTimestamp() { return timestamp; }
  public void setTimestamp(OffsetDateTime timestamp) { this.timestamp = timestamp; }
}

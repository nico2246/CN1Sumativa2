package com.example.consumerubicaciones.entity;

import jakarta.persistence.*;
import java.time.OffsetDateTime;

@Entity
@Table(name = "UBICACION_HISTORICO")
public class UbicacionHistorico {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne(optional = false, fetch = FetchType.LAZY)
  @JoinColumn(name = "VEHICULO_ID", nullable = false)
  private Vehiculo vehiculo;

  @Column(nullable = false)
  private double lat;

  @Column(nullable = false)
  private double lon;

  @Column(name = "EVENT_TS", nullable = false)
  private OffsetDateTime eventTs;

  @Column(name = "RUTA")
  private String ruta;

  public UbicacionHistorico() {}

  public Long getId() { return id; }

  public Vehiculo getVehiculo() { return vehiculo; }
  public void setVehiculo(Vehiculo vehiculo) { this.vehiculo = vehiculo; }

  public double getLat() { return lat; }
  public void setLat(double lat) { this.lat = lat; }

  public double getLon() { return lon; }
  public void setLon(double lon) { this.lon = lon; }

  public OffsetDateTime getEventTs() { return eventTs; }
  public void setEventTs(OffsetDateTime eventTs) { this.eventTs = eventTs; }

  public String getRuta() { return ruta; }
  public void setRuta(String ruta) { this.ruta = ruta; }
}
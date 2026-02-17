package com.example.consumerubicaciones.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "HORARIO")
public class Horario {
  @Id
  @Column(name = "ID")
  private Long id;

  @Column(name = "RUTA")
  private String ruta;

  @Column(name = "PARADA")
  private String parada;

  @Column(name = "HORA_SALIDA")
  private String horaSalida;

  @Column(name = "HORA_LLEGADA")
  private String horaLlegada;

  // getters/setters
}


package com.example.consumerubicaciones.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "VEHICULO")
public class Vehiculo {
  @Id
  @Column(name = "ID")
  private Long id;

  @Column(name = "PATENTE")
  private String patente;

  @Column(name = "RUTA")
  private String ruta;

  @Column(name = "ESTADO")
  private String estado;

  public Vehiculo() {}

  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }

  public String getPatente() { return patente; }
  public void setPatente(String patente) { this.patente = patente; }

  public String getRuta() { return ruta; }
  public void setRuta(String ruta) { this.ruta = ruta; }

  public String getEstado() { return estado; }
  public void setEstado(String estado) { this.estado = estado; }
}




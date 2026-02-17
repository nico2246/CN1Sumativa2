package com.example.producer_horarios.dto;

import java.time.OffsetDateTime;

public class ScheduleUpdateMessage {
  private String busId;
  private String ruta;
  private String evento;
  private String horaLlegada;
  private String horaSalida;
  private OffsetDateTime timestamp;

  public ScheduleUpdateMessage() {}

  // getters/setters...
  public String getBusId() { return busId; }
  public void setBusId(String busId) { this.busId = busId; }
  public String getRuta() { return ruta; }
  public void setRuta(String ruta) { this.ruta = ruta; }
  public String getEvento() { return evento; }
  public void setEvento(String evento) { this.evento = evento; }
  public String getHoraLlegada() { return horaLlegada; }
  public void setHoraLlegada(String horaLlegada) { this.horaLlegada = horaLlegada; }
  public String getHoraSalida() { return horaSalida; }
  public void setHoraSalida(String horaSalida) { this.horaSalida = horaSalida; }
  public OffsetDateTime getTimestamp() { return timestamp; }
  public void setTimestamp(OffsetDateTime timestamp) { this.timestamp = timestamp; }
}

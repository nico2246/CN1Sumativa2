package com.example.consumerubicaciones.listener;

import com.example.consumerubicaciones.entity.UbicacionHistorico;
import com.example.consumerubicaciones.entity.Vehiculo;
import com.example.consumerubicaciones.repository.UbicacionHistoricoRepository;
import com.example.consumerubicaciones.repository.VehiculoRepository;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.Map;

@Component
public class UbicacionesListener {

  private final VehiculoRepository vehiculoRepo;
  private final UbicacionHistoricoRepository ubicacionRepo;

  public UbicacionesListener(VehiculoRepository vehiculoRepo,
                             UbicacionHistoricoRepository ubicacionRepo) {
    this.vehiculoRepo = vehiculoRepo;
    this.ubicacionRepo = ubicacionRepo;
  }

  @RabbitListener(queues = "ubicaciones.queue")
  public void onMessage(Map<String, Object> msg) {

    Long vehiculoId = asLong(msg.get("vehiculoId"));
    if (vehiculoId == null) {
      System.out.println("[CONSUMER-ORACLE] Mensaje inválido (sin vehiculoId): " + msg);
      return;
    }

    Vehiculo vehiculo = vehiculoRepo.findById(vehiculoId).orElse(null);
    if (vehiculo == null) {
      System.out.println("[CONSUMER-ORACLE] No existe VEHICULO.ID=" + vehiculoId + " | msg=" + msg);
      return;
    }

    Double lat = asDouble(msg.get("lat"));
    Double lon = asDouble(msg.get("lon"));
    if (lat == null || lon == null) {
      System.out.println("[CONSUMER-ORACLE] Mensaje inválido (lat/lon nulos): " + msg);
      return;
    }

    UbicacionHistorico u = new UbicacionHistorico();
    u.setVehiculo(vehiculo);
    u.setLat(lat);
    u.setLon(lon);
    u.setRuta(msg.get("rutaActual") != null ? String.valueOf(msg.get("rutaActual")) : vehiculo.getRuta());

    Object ts = msg.get("timestamp");
    u.setEventTs(parseTimestamp(ts)); // ✅ AQUÍ ESTÁ EL FIX

    ubicacionRepo.save(u);

    System.out.println("[CONSUMER-ORACLE] Ubicación guardada vehiculoId=" + vehiculoId +
        " lat=" + u.getLat() + " lon=" + u.getLon() + " ts=" + u.getEventTs());
  }

  private static Long asLong(Object o) {
    if (o == null) return null;
    if (o instanceof Number n) return n.longValue();
    try { return Long.parseLong(o.toString()); } catch (Exception e) { return null; }
  }

  private static Double asDouble(Object o) {
    if (o == null) return null;
    if (o instanceof Number n) return n.doubleValue();
    try { return Double.parseDouble(o.toString()); } catch (Exception e) { return null; }
  }

  /**
   * Soporta:
   * - ISO string: "2026-02-15T23:05:00-03:00"
   * - epoch seconds: 1771205792
   * - epoch millis: 1771205792969
   * - scientific double: 1.7712057929698248E9
   */
  private static OffsetDateTime parseTimestamp(Object ts) {
    if (ts == null) return OffsetDateTime.now();

    // 1) Si viene como String ISO
    if (ts instanceof String s) {
      try {
        return OffsetDateTime.parse(s);
      } catch (Exception ignored) {
        // si no era ISO, intentamos número
        try {
          ts = Double.parseDouble(s);
        } catch (Exception e) {
          return OffsetDateTime.now();
        }
      }
    }

    // 2) Si viene como Number (Long/Integer/Double)
    if (ts instanceof Number n) {
      double value = n.doubleValue();

      // >= 1e12 -> epoch millis ; < 1e12 -> epoch seconds
      long millis = (value >= 1_000_000_000_000d)
          ? (long) value
          : (long) (value * 1000);

      return OffsetDateTime.ofInstant(Instant.ofEpochMilli(millis), ZoneOffset.UTC);
    }

    return OffsetDateTime.now();
  }
}

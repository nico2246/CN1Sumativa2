package com.example.consumerhorariosjson.listener;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.io.File;
import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Map;

@Component
public class HorariosJsonListener {

  private final ObjectMapper mapper = new ObjectMapper();

  // después lo alineamos a Docker env var; por ahora default local
  @Value("${app.outputDir:./out}")
  private String outputDir;

  @RabbitListener(queues = "horarios.queue")
  public void onMessage(Map<String, Object> msg) throws Exception {
    String busId = msg.get("busId") != null ? String.valueOf(msg.get("busId")) : "UNKNOWN";
    String tsRaw = msg.get("timestamp") != null ? String.valueOf(msg.get("timestamp")) : OffsetDateTime.now().toString();

    OffsetDateTime ts;
    try { ts = OffsetDateTime.parse(tsRaw); }
    catch (Exception ex) { ts = OffsetDateTime.now(); }

    String safeTs = ts.format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));

    File dir = new File(outputDir);
    if (!dir.exists()) dir.mkdirs();

    File out = new File(dir, "horario_" + busId + "_" + safeTs + ".json");
    mapper.writerWithDefaultPrettyPrinter().writeValue(out, msg);

    System.out.println("[CONSUMER-JSON] Generado: " + out.getAbsolutePath());
  }
}
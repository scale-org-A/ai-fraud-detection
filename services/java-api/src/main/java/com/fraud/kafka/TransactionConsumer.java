package com.fraud.kafka;

import com.fraud.service.ScoringService;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import java.util.Map;

@Component
@RequiredArgsConstructor
public class TransactionConsumer {
  private final ScoringService service;

  @KafkaListener(topics = "${app.kafka.topic}", groupId = "fraud-api")
  public void handle(Map<String,Object> event) {
    service.scoreAndPersist(event);
  }
}

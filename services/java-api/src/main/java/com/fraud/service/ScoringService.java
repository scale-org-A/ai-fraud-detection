package com.fraud.service;

import com.fraud.entity.ScoredEvent;
import com.fraud.repo.ScoredEventRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class ScoringService {
  private final ModelClient modelClient;
  private final ScoredEventRepo repo;

  public ScoredEvent scoreAndPersist(Map<String,Object> ev) {
    double score = modelClient.score(ev);
    ScoredEvent se = ScoredEvent.builder()
        .amount(toD(ev.get("amount")))
        .merchant((String)ev.getOrDefault("merchant",""))
        .device_id((String)ev.getOrDefault("device_id",""))
        .ip((String)ev.getOrDefault("ip",""))
        .lat(toD(ev.get("lat")))
        .lon(toD(ev.get("lon")))
        .ts(toL(ev.get("ts")))
        .score(score)
        .label(score >= 0.7 ? "fraud" : "legit")
        .build();
    return repo.save(se);
  }

  private Double toD(Object o){ return o==null?null:Double.valueOf(String.valueOf(o)); }
  private Long toL(Object o){ return o==null?null:Long.valueOf(String.valueOf(o)); }
}

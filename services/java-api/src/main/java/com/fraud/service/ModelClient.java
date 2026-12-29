package com.fraud.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.util.Map;

@Service
public class ModelClient {
  private final RestTemplate rt = new RestTemplate();

  @Value("${app.model.url}")
  private String modelUrl;

  public double score(Map<String,Object> payload) {
    HttpHeaders headers = new HttpHeaders();
    headers.setContentType(MediaType.APPLICATION_JSON);
    HttpEntity<Map<String,Object>> req = new HttpEntity<>(payload, headers);
    ResponseEntity<Map> resp = rt.postForEntity(modelUrl, req, Map.class);
    Object s = resp.getBody().get("score");
    return s instanceof Number ? ((Number)s).doubleValue() : Double.parseDouble(String.valueOf(s));
  }
}

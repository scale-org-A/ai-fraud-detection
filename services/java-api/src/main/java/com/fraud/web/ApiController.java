package com.fraud.web;

import com.fraud.entity.ScoredEvent;
import com.fraud.repo.ScoredEventRepo;
import com.fraud.service.ScoringService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class ApiController {

  private final ScoringService scoringService;
  private final ScoredEventRepo repo;

  @GetMapping("/health")
  public Map<String,String> health(){ return Map.of("status","ok"); }

  @PostMapping("/score")
  public ScoredEvent score(@RequestBody Map<String,Object> payload){
    return scoringService.scoreAndPersist(payload);
  }

  @GetMapping("/events")
  public List<ScoredEvent> all(){ return repo.findAll(); }
}

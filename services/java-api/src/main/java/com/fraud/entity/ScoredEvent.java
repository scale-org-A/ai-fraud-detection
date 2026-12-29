package com.fraud.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "scored_events")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class ScoredEvent {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  private Double amount;
  private String merchant;
  private String device_id;
  private String ip;
  private Double lat;
  private Double lon;
  private Long ts;
  private Double score;
  private String label;
}

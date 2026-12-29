package com.fraud.model;

import lombok.Data;

@Data
public class TransactionEvent {
  private double amount;
  private String merchant;
  private String device_id;
  private String ip;
  private double lat;
  private double lon;
  private long ts;
}

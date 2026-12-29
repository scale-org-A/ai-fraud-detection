package com.fraud.repo;

import com.fraud.entity.ScoredEvent;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ScoredEventRepo extends JpaRepository<ScoredEvent, Long> {}

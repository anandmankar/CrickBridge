package com.crickbridge.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.crickbridge.entities.PlayerMatchPerformance;

public interface PlayerMatchPerformanceRepo extends JpaRepository<PlayerMatchPerformance, Long> {

}

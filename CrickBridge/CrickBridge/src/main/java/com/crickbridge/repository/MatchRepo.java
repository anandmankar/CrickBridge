package com.crickbridge.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.crickbridge.entities.Match;

public interface MatchRepo extends JpaRepository<Match, Long> {

}

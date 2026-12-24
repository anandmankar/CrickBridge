package com.crickbridge.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.crickbridge.entities.CompositeMatchScore;
import com.crickbridge.entities.MatchScore;

public interface MatchScoreRepo extends JpaRepository<MatchScore, CompositeMatchScore> {

}

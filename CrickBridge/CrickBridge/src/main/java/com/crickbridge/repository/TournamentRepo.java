package com.crickbridge.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.crickbridge.entities.Tournament;

public interface TournamentRepo extends JpaRepository<Tournament, Long> {

}

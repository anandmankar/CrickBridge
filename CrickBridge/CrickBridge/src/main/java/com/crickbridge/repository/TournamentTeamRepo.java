package com.crickbridge.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.crickbridge.entities.CompositeTournamentTeam;
import com.crickbridge.entities.TournamentTeam;

public interface TournamentTeamRepo extends JpaRepository<TournamentTeam, CompositeTournamentTeam> {

}

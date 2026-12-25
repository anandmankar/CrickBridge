package com.crickbridge.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.crickbridge.entities.CompositeTeamPlayer;
import com.crickbridge.entities.TeamPlayer;

public interface TeamPlayerRepo extends JpaRepository<TeamPlayer, CompositeTeamPlayer> {

}

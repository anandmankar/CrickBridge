package com.crickbridge.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.crickbridge.entities.CompositeTeamPlayer;
import com.crickbridge.entities.Teamplayer;

public interface TeamPlayerRepo extends JpaRepository<Teamplayer, CompositeTeamPlayer> {

}

package com.crickbridge.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.crickbridge.entities.CompositeTeamPlayer;
import com.crickbridge.entities.Status;
import com.crickbridge.entities.TeamPlayer;

public interface TeamPlayerRepo extends JpaRepository<TeamPlayer, CompositeTeamPlayer> {
	long countByStatusAndTeam_Id(Status status, Long id);
	
	List<TeamPlayer> findByTeam_Id(Long teamId);

	List<TeamPlayer> findByPlayer_Id(Long playerId);
	
	List<TeamPlayer> findByTeam_IdAndStatus(Long teamId, Status status);
}

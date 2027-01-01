package com.crickbridge.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.crickbridge.entities.Team;

public interface TeamRepo extends JpaRepository<Team, Long> {
	boolean existsByTeamName(String teamName);
	
	boolean existsByTeamNameAndIdNot(String teamName,Long id);
	
	List<Team> findByTeamCityIgnoreCase(String city);

	List<Team> findByCaptain_Id(Long playerId);
	
	
}

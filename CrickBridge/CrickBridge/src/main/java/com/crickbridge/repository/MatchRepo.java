package com.crickbridge.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.crickbridge.entities.Match;
import com.crickbridge.entities.MatchStatus;

public interface MatchRepo extends JpaRepository<Match, Long> {
	List<Match> findByTournament_TournamentId(Long tournamentId);
	
	//team match history
	List<Match> findByTeamA_IdOrTeamB_Id(Long teamAId, Long teamBId);
	
	//venue history
	List<Match> findByVenue_VenueId(Long venueId);
	
	List<Match> findByScorer_Id(Long userId);
	
	// Filter by status
	List<Match> findByMatchStatus(MatchStatus matchStatus);
	
	boolean existsByTournament_TournamentIdAndMatchNo(
			Long tournamentId,
			Integer matchNo
	);
	
}

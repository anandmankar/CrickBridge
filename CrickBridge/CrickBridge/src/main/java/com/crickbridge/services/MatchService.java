package com.crickbridge.services;

import java.util.List;

import com.crickbridge.dtos.requestdtos.MatchRequestDto;
import com.crickbridge.dtos.requestdtos.MatchResultRequestDto;
import com.crickbridge.dtos.requestdtos.MatchUpdateRequestDto;
import com.crickbridge.dtos.requestdtos.TossRequestDto;
import com.crickbridge.dtos.responsedtos.MatchResponseDto;
import com.crickbridge.entities.MatchStatus;

public interface MatchService {
	MatchResponseDto createMatch(MatchRequestDto request);
	
	MatchResponseDto getMatchById(Long matchId);
	
	List<MatchResponseDto> getAllMatches();
	
	MatchResponseDto updateMatch(Long matchId, MatchUpdateRequestDto request);
	
	void deleteMatch(Long matchId);
	
	// searching and filtering 
	List<MatchResponseDto> getMatchesByTournament(Long tournamentId);
	
	List<MatchResponseDto> getMatchesByVenue(Long venueId);
	
	List<MatchResponseDto> getMatchesByTeam(Long teamId);
	
	List<MatchResponseDto> getMatchesByScorer(Long userId);
	
	List<MatchResponseDto> getMatchesByStatus(MatchStatus status);
	
	// operation related to the match
//	- SCHEDULED → LIVE
//	- LIVE → COMPLETED
//	- SCHEDULED → CANCELLED
	MatchResponseDto updateMatchStatus(Long matchId, MatchStatus matchStatus); //direct match status in parameter
	
	MatchResponseDto recordToss(Long matchId, TossRequestDto request);
	
	MatchResponseDto recordResult(Long matchId, MatchResultRequestDto request);
}

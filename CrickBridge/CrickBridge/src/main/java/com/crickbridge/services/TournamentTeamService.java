package com.crickbridge.services;

import java.util.List;

import com.crickbridge.dtos.requestdtos.TournamentTeamRequestDto;
import com.crickbridge.dtos.responsedtos.TournamentTeamResponseDto;
import com.crickbridge.entities.RegistrationStatus;

public interface TournamentTeamService {
	TournamentTeamResponseDto getTournamentTeamById(Long tourId,Long teamId);
	
	List<TournamentTeamResponseDto> getAll();
	
	List<TournamentTeamResponseDto> getTeamsByTournament(Long id);
	
	List<TournamentTeamResponseDto> getTournamentPlayedByTeam(Long id);
	
	TournamentTeamResponseDto registerTeamForTournament(Long tournamentId, TournamentTeamRequestDto dto);
	
	TournamentTeamResponseDto updateRegistrationStatus(Long tournamentId, Long teamId, RegistrationStatus status);

	TournamentTeamResponseDto withdrawRegistration(Long tournamentId, Long teamId);
}

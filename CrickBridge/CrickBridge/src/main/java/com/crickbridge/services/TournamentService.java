package com.crickbridge.services;

import java.util.List;

import com.crickbridge.dtos.requestdtos.TournamentPatchDto;
import com.crickbridge.dtos.requestdtos.TournamentRequestDto;
import com.crickbridge.dtos.responsedtos.TournamentResponseDto;
import com.crickbridge.entities.TournamentFormat;
import com.crickbridge.entities.TournamentStatus;

public interface TournamentService {
	TournamentResponseDto getTournamentById(Long id);
	
	List<TournamentResponseDto> getAllTournaments();
	
	TournamentResponseDto addNewTournament(TournamentRequestDto dto);
	
	TournamentResponseDto updateTournament(Long id,TournamentPatchDto dto);
	
	List<TournamentResponseDto> getTournamentsByOrganizer(Long userId);

	List<TournamentResponseDto> getTournamentsByStatus(TournamentStatus status);

	List<TournamentResponseDto> getTournamentsByFormat(TournamentFormat format);

	List<TournamentResponseDto> getUpcomingTournaments();

	TournamentResponseDto updateTournamentStatus(Long id, TournamentStatus status);
}

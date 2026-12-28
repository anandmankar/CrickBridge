package com.crickbridge.services;

import java.util.List;

import com.crickbridge.dtos.requestdtos.TournamentPatchDto;
import com.crickbridge.dtos.requestdtos.TournamentRequestDto;
import com.crickbridge.dtos.responsedtos.TournamentResponseDto;

public interface TournamentService {
	TournamentResponseDto getTournamentById(Long id);
	
	List<TournamentResponseDto> getAllTournaments();
	
	TournamentResponseDto addNewTournament(TournamentRequestDto dto);
	
	TournamentResponseDto updateDto(Long id,TournamentPatchDto dto);
}

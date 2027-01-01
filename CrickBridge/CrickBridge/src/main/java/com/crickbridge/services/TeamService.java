package com.crickbridge.services;

import java.util.List;

import com.crickbridge.dtos.requestdtos.TeamRequestDto;
import com.crickbridge.dtos.requestdtos.UpdateTeamDto;
import com.crickbridge.dtos.responsedtos.TeamResponseDto;
import com.crickbridge.entities.Status;

public interface TeamService {
	List<TeamResponseDto> getAllTeams();
	
	TeamResponseDto getTeamById(Long id);
	
	TeamResponseDto deleteTeamById(Long id);
	
	TeamResponseDto addTeam(TeamRequestDto dto);
	
	TeamResponseDto updateTeam(Long id,UpdateTeamDto dto);
	
	List<TeamResponseDto> getTeamsByCity(String city);

	List<TeamResponseDto> getTeamsByCaptain(Long playerId);

	TeamResponseDto changeCaptain(Long teamId, Long playerId);

	TeamResponseDto updateTeamStatus(Long teamId, Status status);
}

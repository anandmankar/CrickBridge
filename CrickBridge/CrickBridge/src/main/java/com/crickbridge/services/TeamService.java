package com.crickbridge.services;

import java.util.List;

import com.crickbridge.dtos.requestdtos.TeamRequestDto;
import com.crickbridge.dtos.requestdtos.UpdateTeamDto;
import com.crickbridge.dtos.responsedtos.TeamResponseDto;

public interface TeamService {
	List<TeamResponseDto> getAllTeams();
	
	TeamResponseDto getTeamById(Long id);
	
	TeamResponseDto deleteTeamById(Long id);
	
	TeamResponseDto addTeam(TeamRequestDto dto);
	
	TeamResponseDto updateTeam(Long id,UpdateTeamDto dto);
}

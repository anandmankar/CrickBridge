package com.crickbridge.services;

import java.util.List;

import com.crickbridge.dtos.requestdtos.TeamPlayerPatchDto;
import com.crickbridge.dtos.requestdtos.TeamPlayerRequestDto;
import com.crickbridge.dtos.responsedtos.TeamPlayerResponseDto;
import com.crickbridge.entities.Status;

public interface TeamPlayerService {
	TeamPlayerResponseDto addNewPlayerToTeam(TeamPlayerRequestDto dto);
	
	List<TeamPlayerResponseDto> getAllPlayers();
	
	TeamPlayerResponseDto getById(Long tId,Long pId);
	
	TeamPlayerResponseDto deleteById(Long tId, Long pId);
	
	TeamPlayerResponseDto updateInfo(Long tId, Long pId,TeamPlayerPatchDto dto);
	
	List<TeamPlayerResponseDto> getPlayersByTeam(Long teamId);

	List<TeamPlayerResponseDto> getTeamsByPlayer(Long playerId);
	
	List<TeamPlayerResponseDto> getActivePlayersByTeam(Long teamId);

	TeamPlayerResponseDto updatePlayerStatus(Long teamId, Long playerId, Status status);
}

package com.crickbridge.services;

import java.util.List;

import com.crickbridge.dtos.requestdtos.PlayerRequestDto;
import com.crickbridge.dtos.requestdtos.UpdatePlayer;
import com.crickbridge.dtos.responsedtos.PlayerResponseDto;
import com.crickbridge.entities.BattingStyle;
import com.crickbridge.entities.BowlingStyle;
import com.crickbridge.entities.PlayerRole;

public interface PlayerService {
	List<PlayerResponseDto> getAllPlayer();
	
	PlayerResponseDto getPlayerById(Long id);
	
	PlayerResponseDto addNewPlayerDetails(Long id,PlayerRequestDto dto);
	
	PlayerResponseDto deletePlayerById(Long id);
	
	PlayerResponseDto updatePlayer(Long id,UpdatePlayer dto);

	List<PlayerResponseDto> getPlayersByRole(PlayerRole role);

	List<PlayerResponseDto> getPlayersByBattingStyle(BattingStyle battingStyle);

	List<PlayerResponseDto> getPlayersByBowlingStyle(BowlingStyle bowlingStyle);

	List<PlayerResponseDto> searchPlayersByName(String name);
}

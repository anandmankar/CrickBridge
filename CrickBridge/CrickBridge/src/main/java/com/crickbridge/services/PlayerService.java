package com.crickbridge.services;

import java.util.List;

import com.crickbridge.dtos.requestdtos.PlayerRequestDto;
import com.crickbridge.dtos.requestdtos.UpdatePlayer;
import com.crickbridge.dtos.responsedtos.PlayerResponseDto;

public interface PlayerService {
	List<PlayerResponseDto> getAllPlayer();
	
	PlayerResponseDto getPlayerById(Long id);
	
	PlayerResponseDto addNewPlayerDetails(Long id,PlayerRequestDto dto);
	
	PlayerResponseDto deletePlayerById(Long id);
	
	PlayerResponseDto updatePlayer(Long id,UpdatePlayer dto);
}

package com.crickbridge.services;

import com.crickbridge.dtos.requestdtos.TeamPlayerRequestDto;
import com.crickbridge.dtos.responsedtos.TeamPlayerResponseDto;

public interface TeamPlayerService {
	TeamPlayerResponseDto addNewPlayerToTeam(TeamPlayerRequestDto dto);
}

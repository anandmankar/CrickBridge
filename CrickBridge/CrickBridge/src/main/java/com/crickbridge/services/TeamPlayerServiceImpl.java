package com.crickbridge.services;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.crickbridge.dtos.requestdtos.TeamPlayerRequestDto;
import com.crickbridge.dtos.responsedtos.TeamPlayerResponseDto;
import com.crickbridge.entities.Status;
import com.crickbridge.entities.TeamPlayer;
import com.crickbridge.exceptions.customexception.ResourceNotFoundException;
import com.crickbridge.repository.PlayerRepo;
import com.crickbridge.repository.TeamPlayerRepo;
import com.crickbridge.repository.TeamRepo;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;

@Service
@Transactional
@AllArgsConstructor
public class TeamPlayerServiceImpl implements TeamPlayerService {
	private final TeamRepo teamRepo;
	private final PlayerRepo playerRepo;
	private final TeamPlayerRepo tpRepo;
	private final ModelMapper model;
	
	@Override
	public TeamPlayerResponseDto addNewPlayerToTeam(TeamPlayerRequestDto dto) {
	    TeamPlayer tp = model.map(dto,TeamPlayer.class);    
	    tp.setPlayer(playerRepo.findById(dto.getPlayerId()).orElseThrow(() -> new ResourceNotFoundException("Player not found")));
	    tp.setTeam(teamRepo.findById(dto.getTeamId()).orElseThrow(() -> new ResourceNotFoundException("Team not found")));
	    tp.setStatus(Status.ACTIVE);
	    TeamPlayer saved = tpRepo.save(tp);
	    
	    TeamPlayerResponseDto response = model.map(saved, TeamPlayerResponseDto.class);

	    response.setTeamId(saved.getTeam().getId());
	    response.setTeamName(saved.getTeam().getTeamName());
	    response.setPlayerId(saved.getPlayer().getId());
	    response.setPlayerName(saved.getPlayer().getUser().getUserFirstName() + " " +saved.getPlayer().getUser().getUserLastName());
        return response;
//		return model.map(, TeamPlayerResponseDto.class);
	}

}

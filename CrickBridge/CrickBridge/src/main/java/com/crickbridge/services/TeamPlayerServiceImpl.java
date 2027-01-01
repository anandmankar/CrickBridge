package com.crickbridge.services;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.crickbridge.dtos.requestdtos.TeamPlayerPatchDto;
import com.crickbridge.dtos.requestdtos.TeamPlayerRequestDto;
import com.crickbridge.dtos.responsedtos.TeamPlayerResponseDto;
import com.crickbridge.entities.CompositeTeamPlayer;
import com.crickbridge.entities.Status;
import com.crickbridge.entities.TeamPlayer;
import com.crickbridge.exceptions.customexception.ResourceNotFoundException;
import com.crickbridge.exceptions.customexception.IllegalArgumentException;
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

	@Override
	public List<TeamPlayerResponseDto> getAllPlayers() {
		List<TeamPlayer> list = tpRepo.findAll();
		
		List<TeamPlayerResponseDto> response = list.stream()
				                                   .map((saved)->{
				                                	   
				                                	   TeamPlayerResponseDto dto = model.map(saved, TeamPlayerResponseDto.class);
				                                	   
				                                	   dto.setTeamId(saved.getTeam().getId());
				                               	       dto.setTeamName(saved.getTeam().getTeamName());
				                               	       dto.setPlayerId(saved.getPlayer().getId());
				                               	       dto.setPlayerName(saved.getPlayer().getUser().getUserFirstName() + " " +saved.getPlayer().getUser().getUserLastName());				                                       				                                	   
				                                	   return dto;
				                                	   })
				                                   .toList();
				                                  
		return response;
	}

	@Override
	public TeamPlayerResponseDto getById(Long tId, Long pId) {
		CompositeTeamPlayer ctp = new CompositeTeamPlayer(tId,pId);
		TeamPlayer player = tpRepo.findById(ctp).orElseThrow(()->new ResourceNotFoundException("Not player found associated to team by given Id"));
		
		TeamPlayerResponseDto response = model.map(player, TeamPlayerResponseDto.class);
		
		response.setTeamId(tId);
		response.setPlayerId(pId);
		response.setTeamName(player.getTeam().getTeamName());
		response.setPlayerName(player.getPlayer().getUser().getUserFirstName()+" "+player.getPlayer().getUser().getUserLastName());
		return response;
	}

	@Override
	public TeamPlayerResponseDto deleteById(Long tId, Long pId) {
		TeamPlayer player = tpRepo.findById(new CompositeTeamPlayer(tId,pId)).orElseThrow(()->new ResourceNotFoundException("Not player found associated to team by given Id"));
        TeamPlayerResponseDto response = model.map(player, TeamPlayerResponseDto.class);
		
		response.setTeamId(tId);
		response.setPlayerId(pId);
		response.setTeamName(player.getTeam().getTeamName());
		response.setPlayerName(player.getPlayer().getUser().getUserFirstName()+" "+player.getPlayer().getUser().getUserLastName());
		
		tpRepo.deleteById(new CompositeTeamPlayer(tId,pId));
		return response;
	}

	@Override
	public TeamPlayerResponseDto updateInfo(Long tId, Long pId,TeamPlayerPatchDto dto) {
		TeamPlayer player = tpRepo.findById(new CompositeTeamPlayer(tId,pId)).orElseThrow(()->new ResourceNotFoundException("Player not found associated with given team"));		
		
		if(dto.getStatus()  == Status.INACTIVE && (player.getLeftDate() == null && dto.getLeftDate() == null) ) {
			throw new IllegalArgumentException("Left date is required for the player to be inactive");
		}
				
		if(dto.getLeftDate() != null ) {
			if(dto.getLeftDate().isBefore(player.getJoiningDate())) {
				throw new IllegalArgumentException("the left date should be after joining date");
			}else {
				dto.setStatus(Status.INACTIVE);
			}
		}
		
		model.map(dto, player);
		TeamPlayer saved = tpRepo.save(player);
		TeamPlayerResponseDto response = model.map(saved, TeamPlayerResponseDto.class);

	    response.setTeamId(saved.getTeam().getId());
	    response.setTeamName(saved.getTeam().getTeamName());
	    response.setPlayerId(saved.getPlayer().getId());
	    response.setPlayerName(saved.getPlayer().getUser().getUserFirstName() + " " +saved.getPlayer().getUser().getUserLastName());
        
	    return response;
	}

	@Override
	public List<TeamPlayerResponseDto> getPlayersByTeam(Long teamId) {

	    if (!teamRepo.existsById(teamId)) {
	        throw new ResourceNotFoundException("Team not found");
	    }

	    List<TeamPlayer> teamPlayers = tpRepo.findByTeam_Id(teamId);

	    return teamPlayers.stream()
	            .map(tp -> model.map(tp, TeamPlayerResponseDto.class))
	            .toList();
	}
	
	@Override
	public List<TeamPlayerResponseDto> getTeamsByPlayer(Long playerId) {

	    if (!playerRepo.existsById(playerId)) {
	        throw new ResourceNotFoundException("Player not found");
	    }

	    List<TeamPlayer> teamPlayers = tpRepo.findByPlayer_Id(playerId);

	    return teamPlayers.stream()
	            .map(tp -> model.map(tp, TeamPlayerResponseDto.class))
	            .toList();
	}
	
	@Override
	public List<TeamPlayerResponseDto> getActivePlayersByTeam(Long teamId) {

	    if (!teamRepo.existsById(teamId)) {
	        throw new ResourceNotFoundException("Team not found");
	    }

	    return tpRepo.findByTeam_IdAndStatus(teamId, Status.ACTIVE)
	            .stream()
	            .map(tp -> {
	                TeamPlayerResponseDto response = model.map(tp, TeamPlayerResponseDto.class);
	                response.setPlayerName(tp.getPlayer().getUser().getUserFirstName() + " " +
	                        tp.getPlayer().getUser().getUserLastName());
	                return response;
	            })
	            .toList();
	}
	
	@Override
	public TeamPlayerResponseDto updatePlayerStatus(Long teamId, Long playerId, Status status) {

	    TeamPlayer player = tpRepo.findById(new CompositeTeamPlayer(teamId, playerId))
	            .orElseThrow(() -> new ResourceNotFoundException("Player not found in this team"));

	    if (status == null) {
	        throw new IllegalArgumentException("Status cannot be null");
	    }

	    player.setStatus(status);

	    TeamPlayer saved = tpRepo.save(player);

	    TeamPlayerResponseDto response = model.map(saved, TeamPlayerResponseDto.class);
	    response.setPlayerName(saved.getPlayer().getUser().getUserFirstName() + " " +
	            saved.getPlayer().getUser().getUserLastName());

	    return response;
	}
	
	
	
}

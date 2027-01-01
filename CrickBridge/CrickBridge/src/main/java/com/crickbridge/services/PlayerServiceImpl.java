package com.crickbridge.services;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.crickbridge.dtos.requestdtos.PlayerRequestDto;
import com.crickbridge.dtos.requestdtos.UpdatePlayer;
import com.crickbridge.dtos.responsedtos.PlayerResponseDto;
import com.crickbridge.entities.BattingStyle;
import com.crickbridge.entities.BowlingStyle;
import com.crickbridge.entities.Player;
import com.crickbridge.entities.PlayerRole;
import com.crickbridge.entities.User;
import com.crickbridge.exceptions.customexception.DuplicateResourceException;
import com.crickbridge.exceptions.customexception.ResourceNotFoundException;
import com.crickbridge.repository.PlayerRepo;
import com.crickbridge.repository.UserRepo;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;

@Service
@Transactional
@AllArgsConstructor
public class PlayerServiceImpl implements PlayerService {
    
	private final PlayerRepo playerRepo;
	private final ModelMapper model;
	private final UserRepo userRepo;
	
	@Override
	public List<PlayerResponseDto> getAllPlayer() {
		List<PlayerResponseDto> list = playerRepo.findAll()
				                                 .stream()
				                                 .map(player->model.map(player, PlayerResponseDto.class))
				                                 .toList();
		
		
		return list;
	}

	@Override
	public PlayerResponseDto getPlayerById(Long id) {
		
		Player player = playerRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Cannot find the Player with given Id"));
		
		return model.map(player, PlayerResponseDto.class);
	}

	@Override
	public PlayerResponseDto addNewPlayerDetails(Long id, PlayerRequestDto dto) {
		User user = userRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Cannot find the user with given Id"));
		
		if(playerRepo.existsById(id)) {
		    throw new DuplicateResourceException("Player with given id already filled the Player details");
		}
		
		Player player = model.map(dto, Player.class);
		player.setUser(user);
		playerRepo.save(player);
		
		return model.map(player, PlayerResponseDto.class);
	}

	@Override
	public PlayerResponseDto deletePlayerById(Long id) {
		Player player = playerRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Player with given id is not found"));
		PlayerResponseDto dto = model.map(player, PlayerResponseDto.class);
		playerRepo.deleteById(id);
		return dto;
	}

	@Override
	public PlayerResponseDto updatePlayer(Long id, UpdatePlayer dto) {
		Player player = playerRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("NO user found to update"));
		if (dto == null) {
		    throw new IllegalArgumentException("Player update details cannot be null");
		}
		model.map(dto, player);
		playerRepo.save(player);
		return model.map(player,PlayerResponseDto.class);
	}
	

	@Override
	public List<PlayerResponseDto> getPlayersByRole(PlayerRole role) {
        
	    if (role == null) {
	        throw new IllegalArgumentException("Player role cannot be null");
	    }

	    return playerRepo.findByPlayerRole(role)
	            .stream()
	            .map(player -> model.map(player, PlayerResponseDto.class))
	            .toList();
	}

	@Override
	public List<PlayerResponseDto> getPlayersByBattingStyle(BattingStyle battingStyle) {

	    if (battingStyle == null) {
	        throw new IllegalArgumentException("Batting style cannot be null");
	    }

	    return playerRepo.findByBattingStyle(battingStyle)
	            .stream()
	            .map(player -> model.map(player, PlayerResponseDto.class))
	            .toList();
	}

	@Override
	public List<PlayerResponseDto> getPlayersByBowlingStyle(BowlingStyle bowlingStyle) {

	    if (bowlingStyle == null) {
	        throw new IllegalArgumentException("Bowling style cannot be null");
	    }

	    return playerRepo.findByBowlingStyle(bowlingStyle)
	            .stream()
	            .map(player -> model.map(player, PlayerResponseDto.class))
	            .toList();
	}

	@Override
	public List<PlayerResponseDto> searchPlayersByName(String name) {

	    if (name == null || name.isBlank()) {
	        throw new IllegalArgumentException("Search name cannot be empty");
	    }

	    return playerRepo.findByUser_UserFirstNameContainingIgnoreCase(name.trim())
	            .stream()
	            .map(player -> model.map(player, PlayerResponseDto.class))
	            .toList();
	}

	
}

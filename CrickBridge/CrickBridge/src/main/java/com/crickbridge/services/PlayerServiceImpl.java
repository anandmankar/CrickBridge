package com.crickbridge.services;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.crickbridge.dtos.requestdtos.PlayerRequestDto;
import com.crickbridge.dtos.requestdtos.UpdatePlayer;
import com.crickbridge.dtos.responsedtos.PlayerResponseDto;
import com.crickbridge.entities.Player;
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
		model.map(dto, player);
		playerRepo.save(player);
		return model.map(player,PlayerResponseDto.class);
	}

}

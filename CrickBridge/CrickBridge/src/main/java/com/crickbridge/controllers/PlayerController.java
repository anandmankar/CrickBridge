package com.crickbridge.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.crickbridge.dtos.requestdtos.PlayerRequestDto;
import com.crickbridge.dtos.requestdtos.UpdatePlayer;
import com.crickbridge.dtos.responsedtos.PlayerResponseDto;
import com.crickbridge.services.PlayerService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;



@RestController
@RequiredArgsConstructor
@RequestMapping("/player")
public class PlayerController {
	private final PlayerService playerService;
	
	@GetMapping("/all")
	public ResponseEntity<List<PlayerResponseDto>> getAllPlayers(){
		return ResponseEntity.ok(playerService.getAllPlayer());
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<PlayerResponseDto> getPlayerById(@PathVariable Long id){
		return ResponseEntity.ok(playerService.getPlayerById(id));
	}
	
	@PostMapping("/{id}")
	public ResponseEntity<PlayerResponseDto> addPlayerDetails(@Valid @RequestBody PlayerRequestDto dto,@PathVariable Long id) {
		//TODO: process POST request
		
		return ResponseEntity.ok(playerService.addNewPlayerDetails(id, dto));
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<PlayerResponseDto> deleteById(@PathVariable Long id){
		return ResponseEntity.ok(playerService.deletePlayerById(id));
	}
	
	@PatchMapping("/{id}")
	public ResponseEntity<PlayerResponseDto> updatePlayer(@PathVariable Long id, @RequestBody UpdatePlayer dto) {
		//TODO: process PUT request
		
		return ResponseEntity.ok(playerService.updatePlayer(id, dto));
	}
}

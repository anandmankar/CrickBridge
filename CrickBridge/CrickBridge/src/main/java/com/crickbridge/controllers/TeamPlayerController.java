package com.crickbridge.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.service.annotation.PatchExchange;

import com.crickbridge.dtos.requestdtos.TeamPlayerPatchDto;
import com.crickbridge.dtos.requestdtos.TeamPlayerRequestDto;
import com.crickbridge.dtos.responsedtos.TeamPlayerResponseDto;
import com.crickbridge.services.TeamPlayerService;

import org.springframework.web.bind.annotation.RequestBody;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/team-player")
@RequiredArgsConstructor
public class TeamPlayerController {
	
	private final TeamPlayerService tpService;
	
	@PostMapping("/add-new")
	public ResponseEntity<TeamPlayerResponseDto> addNewPlayerToTeam(@Valid @RequestBody TeamPlayerRequestDto dto){
		return ResponseEntity.status(HttpStatus.CREATED).body(tpService.addNewPlayerToTeam(dto));
	}
	
	@GetMapping("/all")
	public ResponseEntity<List<TeamPlayerResponseDto>> allPlayers(){
		return ResponseEntity.status(HttpStatus.OK).body(tpService.getAllPlayers());
	}
	
	@GetMapping("/{tId}/{pId}")
	public ResponseEntity<TeamPlayerResponseDto> getByIds(@PathVariable Long tId, @PathVariable Long pId){
		return ResponseEntity.status(HttpStatus.OK).body(tpService.getById(tId, pId));
	}
	
	@DeleteMapping("/{tId}/{pId}")
	public ResponseEntity<TeamPlayerResponseDto> deleteByIds(@PathVariable Long tId, @PathVariable Long pId){
		return ResponseEntity.status(HttpStatus.OK).body(tpService.deleteById(tId, pId));
	}
	
	@PatchExchange("/{tId}/{pId}")
	public ResponseEntity<TeamPlayerResponseDto> updateTeamPlayer(@PathVariable Long tId, @PathVariable Long pId,@RequestBody TeamPlayerPatchDto dto){
		return ResponseEntity.status(HttpStatus.OK).body(tpService.updateInfo(tId, pId, dto));
	}
	
	@GetMapping("/team/{teamId}")
	public ResponseEntity<List<TeamPlayerResponseDto>> getPlayersByTeam(
	        @PathVariable Long teamId) {

	    return ResponseEntity.ok(tpService.getPlayersByTeam(teamId));
	}
	
	@GetMapping("/player/{playerId}")
	public ResponseEntity<List<TeamPlayerResponseDto>> getTeamsByPlayer(
	        @PathVariable Long playerId) {

	    return ResponseEntity.ok(tpService.getTeamsByPlayer(playerId));
	}
}	
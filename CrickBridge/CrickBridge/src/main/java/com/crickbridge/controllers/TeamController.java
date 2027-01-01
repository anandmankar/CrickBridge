package com.crickbridge.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.crickbridge.dtos.requestdtos.TeamRequestDto;
import com.crickbridge.dtos.requestdtos.UpdateTeamDto;
import com.crickbridge.dtos.responsedtos.TeamResponseDto;
import com.crickbridge.entities.Status;
import com.crickbridge.services.TeamService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;


@RestController
@RequiredArgsConstructor
@RequestMapping("/team")
public class TeamController {
	
	private final TeamService teamService;
	
	@GetMapping("/all")
	public ResponseEntity<List<TeamResponseDto>> getAllTeams(){
		return ResponseEntity.ok(teamService.getAllTeams());
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<TeamResponseDto> getById(@PathVariable Long id){
		return ResponseEntity.ok(teamService.getTeamById(id));
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<TeamResponseDto> deleteById(@PathVariable Long id){
		return ResponseEntity.ok(teamService.deleteTeamById(id));
	}
	
	@PostMapping("/newTeam")
	public ResponseEntity<TeamResponseDto> addNewTeam(@Valid @RequestBody TeamRequestDto dto) {
		 return ResponseEntity.status(HttpStatus.CREATED).body(teamService.addTeam(dto));
	}
	
	@PatchMapping("/{id}")
	public ResponseEntity<TeamResponseDto> updateTeam(@PathVariable Long id,@Valid @RequestBody UpdateTeamDto dto){
		return ResponseEntity.status(HttpStatus.OK).body(teamService.updateTeam(id, dto));
	}
	
	@GetMapping("/city/{city}")
	public ResponseEntity<List<TeamResponseDto>> getTeamsByCity(@PathVariable String city) {
	    return ResponseEntity.ok(teamService.getTeamsByCity(city));
	}

	@GetMapping("/captain/{playerId}")
	public ResponseEntity<List<TeamResponseDto>> getTeamsByCaptain(@PathVariable Long playerId) {
	    return ResponseEntity.ok(teamService.getTeamsByCaptain(playerId));
	}

	@PatchMapping("/{id}/captain/{playerId}")
	public ResponseEntity<TeamResponseDto> changeCaptain(@PathVariable Long id, @PathVariable Long playerId) {
	    return ResponseEntity.ok(teamService.changeCaptain(id, playerId));
	}

	@PatchMapping("/{id}/status")
	public ResponseEntity<TeamResponseDto> updateTeamStatus(@PathVariable Long id, @RequestParam Status status) {
	    return ResponseEntity.ok(teamService.updateTeamStatus(id, status));
	}
}

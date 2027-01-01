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

import com.crickbridge.dtos.requestdtos.TournamentTeamRequestDto;
import com.crickbridge.dtos.responsedtos.TournamentTeamResponseDto;
import com.crickbridge.entities.RegistrationStatus;
import com.crickbridge.services.TournamentTeamService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/tournament-team")
public class TournamentTeamController {
	private final TournamentTeamService ttService;
	
	@GetMapping("/{tourId}/{teamId}")
	public ResponseEntity<TournamentTeamResponseDto> getById(@PathVariable Long tourId,@PathVariable Long teamId){
		return ResponseEntity.ok(ttService.getTournamentTeamById(tourId, teamId));
	}
		
	@GetMapping("/all")
	public ResponseEntity<List<TournamentTeamResponseDto>> getAll(){
		return ResponseEntity.ok(ttService.getAll());
	}
	
	@GetMapping("/tournament/{tId}")
	public  ResponseEntity<List<TournamentTeamResponseDto>> getAllByTournament(@PathVariable Long tId){
		return ResponseEntity.ok(ttService.getTeamsByTournament(tId));
	}

	@GetMapping("/team/{tId}")
	public  ResponseEntity<List<TournamentTeamResponseDto>> getAllByTeam(@PathVariable Long tId){
		return ResponseEntity.ok(ttService.getTournamentPlayedByTeam(tId));
	}
	
	@PostMapping("/{tourId}")
	public ResponseEntity<TournamentTeamResponseDto> registerTeamForTournament(@PathVariable Long tourId,@Valid @RequestBody TournamentTeamRequestDto dto){
		return ResponseEntity.status(HttpStatus.CREATED).body(ttService.registerTeamForTournament(tourId, dto));
	}
	
	@PatchMapping("/{tourId}/{teamId}/status")
	public ResponseEntity<TournamentTeamResponseDto> updateRegistrationStatus(@PathVariable Long tourId, @PathVariable Long teamId, @RequestParam RegistrationStatus status) {
	    return ResponseEntity.ok(ttService.updateRegistrationStatus(tourId, teamId, status));
	}
	
	@DeleteMapping("/{tourId}/{teamId}")
	public ResponseEntity<TournamentTeamResponseDto> withdrawRegistration(@PathVariable Long tourId, @PathVariable Long teamId) {
	    return ResponseEntity.ok(ttService.withdrawRegistration(tourId, teamId));
	}
}

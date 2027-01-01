package com.crickbridge.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.crickbridge.dtos.requestdtos.TournamentRequestDto;
import com.crickbridge.dtos.responsedtos.TournamentResponseDto;
import com.crickbridge.entities.TournamentFormat;
import com.crickbridge.entities.TournamentStatus;
import com.crickbridge.services.TournamentService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@RestController
@RequestMapping("/tournament")
public class TournamentController {
	
	private final TournamentService tournamentService;
	
	@GetMapping("/{id}")
	public ResponseEntity<TournamentResponseDto> getById(@PathVariable Long id){
		return ResponseEntity.ok(tournamentService.getTournamentById(id));
	}
	
	@GetMapping("/all")
	public ResponseEntity<List<TournamentResponseDto>> getAllTournaments(){
		return ResponseEntity.ok(tournamentService.getAllTournaments());
	}
	
	@PostMapping("/new")
	public ResponseEntity<TournamentResponseDto> addTournament(@Valid @RequestBody TournamentRequestDto dto){
		return ResponseEntity.status(HttpStatus.CREATED).body(tournamentService.addNewTournament(dto));
	}
	
	@GetMapping("/organizer/{userId}")
	public ResponseEntity<List<TournamentResponseDto>> getByOrganizer(@PathVariable Long userId) {
	    return ResponseEntity.ok(tournamentService.getTournamentsByOrganizer(userId));
	}

	@GetMapping("/status/{status}")
	public ResponseEntity<List<TournamentResponseDto>> getByStatus(@PathVariable TournamentStatus status) {
	    return ResponseEntity.ok(tournamentService.getTournamentsByStatus(status));
	}

	@GetMapping("/format/{format}")
	public ResponseEntity<List<TournamentResponseDto>> getByFormat(@PathVariable TournamentFormat format) {
	    return ResponseEntity.ok(tournamentService.getTournamentsByFormat(format));
	}

	@GetMapping("/upcoming")
	public ResponseEntity<List<TournamentResponseDto>> getUpcoming() {
	    return ResponseEntity.ok(tournamentService.getUpcomingTournaments());
	}

	@PatchMapping("/{id}/status")
	public ResponseEntity<TournamentResponseDto> updateStatus(@PathVariable Long id, @RequestParam TournamentStatus status) {
	    return ResponseEntity.ok(tournamentService.updateTournamentStatus(id, status));
	}
}


package com.crickbridge.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.crickbridge.dtos.requestdtos.MatchRequestDto;
import com.crickbridge.dtos.requestdtos.MatchResultRequestDto;
import com.crickbridge.dtos.requestdtos.MatchUpdateRequestDto;
import com.crickbridge.dtos.requestdtos.TossRequestDto;
import com.crickbridge.dtos.responsedtos.MatchResponseDto;
import com.crickbridge.entities.MatchStatus;
import com.crickbridge.services.MatchService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/matches")
@RequiredArgsConstructor
public class MatchController {
	
	private final MatchService matchService;
	
	//post
	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public MatchResponseDto createMatch(
			@Valid @RequestBody MatchRequestDto request) {
		return matchService.createMatch(request);
	}
	
	@GetMapping("/{matchId}")
	public MatchResponseDto getMatchById(@PathVariable Long matchId) {
		return matchService.getMatchById(matchId);
	}
	
	@GetMapping
	public List<MatchResponseDto> getAllMatches() {
		return matchService.getAllMatches();
	}
	
//	updateMatch(Long matchId, MatchUpdateRequestDto request)
	@PutMapping("/{matchId}")
	public MatchResponseDto updateMatch(
			@PathVariable Long matchId, 
			@Valid @RequestBody MatchUpdateRequestDto request) {
		
		return matchService.updateMatch(matchId, request);
	}
	
	@DeleteMapping("/{matchId}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void deleteMatch(@PathVariable Long matchId) {
		matchService.deleteMatch(matchId);
	}
	
//	getMatchesByTournament
	@GetMapping("/tournament/{tournamentId}")
	public List<MatchResponseDto> getMatchesByTournament(@PathVariable Long tournamentId) {
		return matchService.getMatchesByTournament(tournamentId);
	}
	
//	getMatchesByVenue
	@GetMapping("/venue/{venueId}")
	public List<MatchResponseDto> getMatchesByVenue(@PathVariable Long venueId) {
		return matchService.getMatchesByVenue(venueId);
	}
	
//	getMatchesByTeam
	@GetMapping("/team/{teamId}")
	public List<MatchResponseDto> getMatchesByTeam(@PathVariable Long teamId) {
		return matchService.getMatchesByTeam(teamId);
	}
	
//	getMatchesByScorer
	@GetMapping("/scorer/{userId}")
	public List<MatchResponseDto> getMatchesByScorer(@PathVariable Long userId) {
		return matchService.getMatchesByScorer(userId);
	}
	
//	getMatchesByStatus
	@GetMapping("/status/{status}")
	public List<MatchResponseDto> getMatchesByStatus(@PathVariable MatchStatus status) {
		return matchService.getMatchesByStatus(status);
	}
	
//	updateMatchStatus
	@PatchMapping("/{matchId}/status")
	public MatchResponseDto updateMatchStatus(
			@PathVariable Long matchId,
			@RequestParam MatchStatus status) {
		return matchService.updateMatchStatus(matchId, status);
	}
	
//	recordToss
	@PatchMapping("/{matchId}/toss")
	public MatchResponseDto recordToss(
			@PathVariable Long matchId, 
			@Valid @RequestBody TossRequestDto request) {
		return matchService.recordToss(matchId, request);
	}
	
//	recordResult
	@PatchMapping("/{matchId}/result")
	public MatchResponseDto recordResult(
	        @PathVariable Long matchId,
	        @Valid @RequestBody MatchResultRequestDto request) {

	    return matchService.recordResult(matchId, request);
	}
	
}

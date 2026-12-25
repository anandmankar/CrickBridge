package com.crickbridge.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
}

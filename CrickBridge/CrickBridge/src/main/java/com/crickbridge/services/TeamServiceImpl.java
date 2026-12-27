package com.crickbridge.services;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.crickbridge.dtos.requestdtos.TeamRequestDto;
import com.crickbridge.dtos.requestdtos.UpdateTeamDto;
import com.crickbridge.dtos.responsedtos.TeamResponseDto;
import com.crickbridge.entities.Status;
import com.crickbridge.entities.Team;
import com.crickbridge.exceptions.customexception.DuplicateResourceException;
import com.crickbridge.exceptions.customexception.ResourceNotFoundException;
import com.crickbridge.repository.PlayerRepo;
import com.crickbridge.repository.TeamRepo;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;

@Service
@Transactional
@AllArgsConstructor
public class TeamServiceImpl implements TeamService {

	private final TeamRepo teamRepo;
	private final ModelMapper model;
	private final PlayerRepo playerRepo;
	
	@Override
	public List<TeamResponseDto> getAllTeams() {
		
		return teamRepo.findAll().stream().map(team->model.map(team, TeamResponseDto.class)).toList();
	}

	@Override
	public TeamResponseDto getTeamById(Long id) {
		
		return model.map(teamRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("No Team found with such Id")),TeamResponseDto.class);
	}

	@Override
	public TeamResponseDto deleteTeamById(Long id) {
		Team team = teamRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("No team Found with given id"));
		TeamResponseDto dto = model.map(team, TeamResponseDto.class);
		teamRepo.deleteById(id);
		
		return dto;
	}

	@Override
	public TeamResponseDto addTeam(TeamRequestDto dto) {
		if(teamRepo.existsByTeamName(dto.getTeamName())){
			throw new DuplicateResourceException("Team with same team name already exists");
		}
		
		Team team = model.map(dto, Team.class);
		team.setStatus(dto.getStatus() == null ? Status.ACTIVE : dto.getStatus());
		team.setCaptain(playerRepo.findById(dto.getCaptainId()).orElseThrow(()->new ResourceNotFoundException("captain Player not found")));
		Team t = teamRepo.save(team);
		return model.map(t, TeamResponseDto.class);
	}

	@Override
	public TeamResponseDto updateTeam(Long id, UpdateTeamDto dto) {
		Team team = teamRepo.findById(id).orElseThrow(()-> new ResourceNotFoundException("No Team with given id"));
		if (dto.getTeamName() != null && teamRepo.existsByTeamNameAndIdNot(dto.getTeamName(), id)) {
			    throw new DuplicateResourceException("Team name already exists");
			}	
		model.map(dto, team);
		if (dto.getCaptainId() != null) {
		    team.setCaptain(playerRepo.findById(dto.getCaptainId()).orElseThrow(() -> new ResourceNotFoundException("Captain not found")));
		}
	    return model.map(teamRepo.save(team),TeamResponseDto.class);	
	}

}

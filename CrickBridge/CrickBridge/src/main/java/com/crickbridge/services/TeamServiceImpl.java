package com.crickbridge.services;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.crickbridge.dtos.requestdtos.TeamRequestDto;
import com.crickbridge.dtos.requestdtos.UpdateTeamDto;
import com.crickbridge.dtos.responsedtos.TeamResponseDto;
import com.crickbridge.entities.Player;
import com.crickbridge.entities.Role;
import com.crickbridge.entities.Status;
import com.crickbridge.entities.Team;
import com.crickbridge.entities.User;
import com.crickbridge.exceptions.customexception.DuplicateResourceException;
import com.crickbridge.exceptions.customexception.ResourceNotFoundException;
import com.crickbridge.repository.PlayerRepo;
import com.crickbridge.repository.TeamPlayerRepo;
import com.crickbridge.repository.TeamRepo;
import com.crickbridge.repository.TournamentTeamRepo;
import com.crickbridge.repository.UserRepo;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;

@Service
@Transactional
@AllArgsConstructor
public class TeamServiceImpl implements TeamService {

	private final TeamRepo teamRepo;
	private final ModelMapper model;
	private final PlayerRepo playerRepo;
	private final TeamPlayerRepo teamPlayerRepo;
	private final TournamentTeamRepo tournamentTeamRepo;
	private final UserRepo userRepo;
	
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
        Team team = teamRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("No team found with given id"));

        if (!teamPlayerRepo.findByTeam_Id(id).isEmpty()) {
            throw new IllegalArgumentException("Cannot delete team because players are associated with it");
        }

        if (!tournamentTeamRepo.findByTeam_Id(id).isEmpty()) {
            throw new IllegalArgumentException("Cannot delete team because tournament registrations exist");
        }

        TeamResponseDto dto = model.map(team, TeamResponseDto.class);
        teamRepo.delete(team);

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
	
	@Override
	public List<TeamResponseDto> getTeamsByCity(String city) {
	    if (city == null || city.isBlank()) {
	        throw new IllegalArgumentException("City cannot be empty");
	    }

	    return teamRepo.findByTeamCityIgnoreCase(city.trim()).stream()
	            .map(team -> model.map(team, TeamResponseDto.class))
	            .toList();
	}

	@Override
	public List<TeamResponseDto> getTeamsByCaptain(Long playerId) {
	    if (!playerRepo.existsById(playerId)) {
	        throw new ResourceNotFoundException("Captain not found");
	    }

	    return teamRepo.findByCaptain_Id(playerId).stream()
	            .map(team -> model.map(team, TeamResponseDto.class))
	            .toList();
	}

	
	@Override
	public TeamResponseDto changeCaptain(Long teamId, Long playerId) {

	    Team team = teamRepo.findById(teamId).orElseThrow(() -> new ResourceNotFoundException("Team not found"));
	    Player player = playerRepo.findById(playerId).orElseThrow(() -> new ResourceNotFoundException("Player not found"));

	    Player previousCaptain = team.getCaptain();

	    if (!previousCaptain.getId().equals(playerId)) {

	        boolean captainsAnotherTeam = teamRepo.findByCaptain_Id(previousCaptain.getId())
	                .stream()
	                .anyMatch(t -> !t.getId().equals(teamId));

	        if (!captainsAnotherTeam) {
	            previousCaptain.getUser().setRole(Role.PLAYER);
	            userRepo.save(previousCaptain.getUser());
	        }
	    }

	    User newCaptain = player.getUser();
	    newCaptain.setRole(Role.TEAM_CAPTAIN);
	    userRepo.save(newCaptain);

	    team.setCaptain(player);

	    return model.map(teamRepo.save(team), TeamResponseDto.class);
	}

	@Override
	public TeamResponseDto updateTeamStatus(Long teamId, Status status) {
	    Team team = teamRepo.findById(teamId).orElseThrow(() -> new ResourceNotFoundException("Team not found"));

	    if (status == null) {
	        throw new IllegalArgumentException("Team status cannot be null");
	    }

	    team.setStatus(status);
	    teamRepo.save(team);

	    return model.map(team, TeamResponseDto.class);
	}

}

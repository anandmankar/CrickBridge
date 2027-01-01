package com.crickbridge.services;

import java.time.LocalDate;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.crickbridge.dtos.requestdtos.TournamentTeamRequestDto;
import com.crickbridge.dtos.responsedtos.TournamentTeamResponseDto;
import com.crickbridge.entities.CompositeTournamentTeam;
import com.crickbridge.entities.RegistrationStatus;
import com.crickbridge.entities.Status;
import com.crickbridge.entities.Team;
import com.crickbridge.entities.Tournament;
import com.crickbridge.entities.TournamentTeam;
import com.crickbridge.exceptions.customexception.ResourceNotFoundException;
import com.crickbridge.repository.TeamPlayerRepo;
import com.crickbridge.repository.TeamRepo;
import com.crickbridge.repository.TournamentRepo;
import com.crickbridge.repository.TournamentTeamRepo;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;

@Service
@Transactional
@AllArgsConstructor
public class TournamentTeamServiceImpl implements TournamentTeamService {
	private final TournamentTeamRepo ttRepo;
	private final ModelMapper model;
	private final TeamRepo teamRepo;
	private final TournamentRepo tournamentRepo;
	private final TeamPlayerRepo tpRepo;
	
	@Override
	public TournamentTeamResponseDto getTournamentTeamById(Long tourId, Long teamId) {
		TournamentTeam tournamentTeam = ttRepo.findById(new CompositeTournamentTeam(tourId,teamId)).orElseThrow(()-> new ResourceNotFoundException("No team belongs to given tournament found"));
		TournamentTeamResponseDto response = model.map(tournamentTeam, TournamentTeamResponseDto.class);
		response.setTeamId(teamId);
		response.setTournamentId(tourId);
		response.setTeamName(tournamentTeam.getTeam().getTeamName());
		response.setTournamentName(tournamentTeam.getTournament().getTournamentName());
		response.setCaptainId(tournamentTeam.getTeam().getCaptain().getId());
		response.setCaptainName(tournamentTeam.getTeam().getCaptain().getUser().getUserFirstName()+" "+tournamentTeam.getTeam().getCaptain().getUser().getUserLastName());
		return response;
	}

	@Override
	public List<TournamentTeamResponseDto> getAll() {
		List<TournamentTeam> tournamentTeams = ttRepo.findAll();
		List<TournamentTeamResponseDto> responses = tournamentTeams.stream()
				                                                  .map(tournamentTeam -> {
				                                                	  TournamentTeamResponseDto response = model.map(tournamentTeam, TournamentTeamResponseDto.class);
				                                              		response.setTeamId(tournamentTeam.getTeam().getId());
				                                              		response.setTournamentId(tournamentTeam.getTournament().getTournamentId());
				                                              		response.setTeamName(tournamentTeam.getTeam().getTeamName());
				                                              		response.setTournamentName(tournamentTeam.getTournament().getTournamentName());
				                                              		response.setCaptainId(tournamentTeam.getTeam().getCaptain().getId());
				                                              		response.setCaptainName(tournamentTeam.getTeam().getCaptain().getUser().getUserFirstName()+" "+tournamentTeam.getTeam().getCaptain().getUser().getUserLastName());				                                            	
				                                              		return response;
				                                                  }).toList();
		return responses;
	}

	@Override
	public List<TournamentTeamResponseDto> getTeamsByTournament(Long id) {
		List<TournamentTeam> tournamentTeams = ttRepo.findByTournament_TournamentId(id);
		List<TournamentTeamResponseDto> responses = tournamentTeams.stream()
                .map(tournamentTeam -> {
              	  TournamentTeamResponseDto response = model.map(tournamentTeam, TournamentTeamResponseDto.class);
            		response.setTeamId(tournamentTeam.getTeam().getId());
            		response.setTournamentId(tournamentTeam.getTournament().getTournamentId());
            		response.setTeamName(tournamentTeam.getTeam().getTeamName());
            		response.setTournamentName(tournamentTeam.getTournament().getTournamentName());
            		response.setCaptainId(tournamentTeam.getTeam().getCaptain().getId());
            		response.setCaptainName(tournamentTeam.getTeam().getCaptain().getUser().getUserFirstName()+" "+tournamentTeam.getTeam().getCaptain().getUser().getUserLastName());
            		return response;
                }).toList();
        return responses;
	}

	@Override
	public List<TournamentTeamResponseDto> getTournamentPlayedByTeam(Long id) {
		List<TournamentTeam> tournamentTeams = ttRepo.findByTeam_Id(id);
		List<TournamentTeamResponseDto> responses = tournamentTeams.stream()
                .map(tournamentTeam -> {
              	  TournamentTeamResponseDto response = model.map(tournamentTeam, TournamentTeamResponseDto.class);
            		response.setTeamId(tournamentTeam.getTeam().getId());
            		response.setTournamentId(tournamentTeam.getTournament().getTournamentId());
            		response.setTeamName(tournamentTeam.getTeam().getTeamName());
            		response.setTournamentName(tournamentTeam.getTournament().getTournamentName());
            		response.setCaptainId(tournamentTeam.getTeam().getCaptain().getId());
            		response.setCaptainName(tournamentTeam.getTeam().getCaptain().getUser().getUserFirstName()+" "+tournamentTeam.getTeam().getCaptain().getUser().getUserLastName());
            		return response;
                }).toList();
        return responses;
		
	}


	@Override
	public TournamentTeamResponseDto registerTeamForTournament(Long tournamentId, TournamentTeamRequestDto dto) {
		    Tournament tournament = tournamentRepo.findById(tournamentId)
			    .orElseThrow(() -> new ResourceNotFoundException("Tournament not found"));
		    
		 // Check registration deadline
		    if (tournament.getRegistrationDeadline().isBefore(LocalDate.now())) {
		 	    throw new IllegalArgumentException("Registration deadline has passed");
		    }
			Team team = teamRepo.findById(dto.getTeamId())
			    .orElseThrow(() -> new ResourceNotFoundException("Team not found"));

			long activePlayers = tpRepo.countByStatusAndTeam_Id(Status.ACTIVE, team.getId());

			if (activePlayers < 15) {
			    throw new IllegalArgumentException("Team must have at least 15 active players");
			}

			CompositeTournamentTeam compositeId =
			    new CompositeTournamentTeam(tournamentId, team.getId());

			if (ttRepo.existsById(compositeId)) {
			    throw new IllegalArgumentException("Team is already registered in this tournament");
			}
			
			TournamentTeam tt = new TournamentTeam() ;
			tt.setTournament(tournament);
			tt.setTeam(team);
			tt.setRegistrationDate(LocalDate.now());
			tt.setStatus(RegistrationStatus.PENDING);
			
			TournamentTeam tournamentTeam =ttRepo.save(tt);
			TournamentTeamResponseDto response = model.map(tournamentTeam, TournamentTeamResponseDto.class);
			response.setTeamId(tournamentTeam.getTeam().getId());
			response.setTournamentId(tournament.getTournamentId());
			response.setTeamName(tournamentTeam.getTeam().getTeamName());
			response.setTournamentName(tournamentTeam.getTournament().getTournamentName());
			response.setCaptainId(tournamentTeam.getTeam().getCaptain().getId());
			response.setCaptainName(tournamentTeam.getTeam().getCaptain().getUser().getUserFirstName()+" "+tournamentTeam.getTeam().getCaptain().getUser().getUserLastName());
			return response;		
	}
	
	@Override
	public TournamentTeamResponseDto updateRegistrationStatus(Long tournamentId, Long teamId, RegistrationStatus status) {
	    if (status == null) {
	        throw new IllegalArgumentException("Registration status cannot be null");
	    }

	    TournamentTeam tournamentTeam = ttRepo.findById(new CompositeTournamentTeam(tournamentId, teamId))
	            .orElseThrow(() -> new ResourceNotFoundException("Registration not found"));

	    tournamentTeam.setStatus(status);
	    TournamentTeam saved = ttRepo.save(tournamentTeam);

	    TournamentTeamResponseDto response = model.map(saved, TournamentTeamResponseDto.class);
	    response.setTeamId(saved.getTeam().getId());
	    response.setTournamentId(saved.getTournament().getTournamentId());
	    response.setTeamName(saved.getTeam().getTeamName());
	    response.setTournamentName(saved.getTournament().getTournamentName());
	    response.setCaptainId(saved.getTeam().getCaptain().getId());
	    response.setCaptainName(saved.getTeam().getCaptain().getUser().getUserFirstName() + " " + saved.getTeam().getCaptain().getUser().getUserLastName());

	    return response;
	}
	
	@Override
	public TournamentTeamResponseDto withdrawRegistration(Long tournamentId, Long teamId) {
	    TournamentTeam tournamentTeam = ttRepo.findById(new CompositeTournamentTeam(tournamentId, teamId))
	            .orElseThrow(() -> new ResourceNotFoundException("Registration not found"));

	    TournamentTeamResponseDto response = model.map(tournamentTeam, TournamentTeamResponseDto.class);
	    response.setTeamId(tournamentTeam.getTeam().getId());
	    response.setTournamentId(tournamentTeam.getTournament().getTournamentId());
	    response.setTeamName(tournamentTeam.getTeam().getTeamName());
	    response.setTournamentName(tournamentTeam.getTournament().getTournamentName());
	    response.setCaptainId(tournamentTeam.getTeam().getCaptain().getId());
	    response.setCaptainName(tournamentTeam.getTeam().getCaptain().getUser().getUserFirstName() + " " + tournamentTeam.getTeam().getCaptain().getUser().getUserLastName());

	    ttRepo.delete(tournamentTeam);

	    return response;
	}
	
}

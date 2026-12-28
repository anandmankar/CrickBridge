package com.crickbridge.services;

import java.time.LocalDate;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.crickbridge.dtos.requestdtos.TournamentPatchDto;
import com.crickbridge.dtos.requestdtos.TournamentRequestDto;
import com.crickbridge.dtos.responsedtos.TournamentResponseDto;
import com.crickbridge.entities.Tournament;
import com.crickbridge.entities.TournamentStatus;
import com.crickbridge.exceptions.customexception.ResourceNotFoundException;
import com.crickbridge.repository.TournamentRepo;
import com.crickbridge.repository.UserRepo;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;

@AllArgsConstructor
@Service
@Transactional
public class TournamentServiceImpl implements TournamentService {
	
	private final TournamentRepo tournamentRepo ; 
	private final UserRepo userRepo;
	private final ModelMapper model;

	@Override
	public TournamentResponseDto getTournamentById(Long id) {
		Tournament tournament = tournamentRepo.findById(id).orElseThrow(()-> new ResourceNotFoundException("No tournament found with given Id"));
		
		TournamentResponseDto response = model.map(tournament, TournamentResponseDto.class);
		
		response.setOrganizerId(tournament.getOrganizer().getId());
		response.setOrganizerName(tournament.getOrganizer().getUserFirstName()+" "+tournament.getOrganizer().getUserLastName());
		return response;
	}

	@Override
	public List<TournamentResponseDto> getAllTournaments() {
		List<Tournament> tournaments = tournamentRepo.findAll();
		List<TournamentResponseDto> response = tournaments.stream()
				                                          .map((tournament -> {
				                                        	  TournamentResponseDto dto = model.map(tournament, TournamentResponseDto.class);
				                                        	  dto.setOrganizerId(tournament.getOrganizer().getId());
				                                      		  dto.setOrganizerName(tournament.getOrganizer().getUserFirstName()+" "+tournament.getOrganizer().getUserLastName());
				                                      		
				                                        	  return dto;
				                                          })).toList();
		return response;
	}

	@Override
	public TournamentResponseDto addNewTournament(TournamentRequestDto dto) {
		
		if(dto.getEndDate().isBefore(dto.getStartDate())) {
			throw new IllegalArgumentException("End date must be after start date");
		}
		if(dto.getRegistrationDeadline().isAfter(dto.getStartDate())) {
			throw new IllegalArgumentException("Registration deadline must be before start date");
		}
		Tournament tournament = model.map(dto, Tournament.class);
		tournament.setOrganizer(userRepo.findById(dto.getOrganizerId()).orElseThrow(()-> new ResourceNotFoundException("No organiser is found")));
		tournament.setStatus(TournamentStatus.UPCOMING);
		Tournament saved = tournamentRepo.save(tournament);
        TournamentResponseDto response = model.map(saved, TournamentResponseDto.class);
		
		response.setOrganizerId(saved.getOrganizer().getId());
		response.setOrganizerName(saved.getOrganizer().getUserFirstName()+" "+saved.getOrganizer().getUserLastName());
		return response;
	}

	@Override
	public TournamentResponseDto updateDto(Long id, TournamentPatchDto dto) {			
		Tournament tournament = tournamentRepo.findById(id).orElseThrow(()-> new ResourceNotFoundException("No tournament found with given Id"));	
		
		LocalDate finalRegistrationDeadline = tournament.getRegistrationDeadline();
		LocalDate finalStartDate = tournament.getStartDate();
		LocalDate finalEndDate = tournament.getEndDate();
		
		if(dto.getRegistrationDeadline() != null) {
			finalRegistrationDeadline = dto.getRegistrationDeadline();
		}
		if(dto.getStartDate() != null) {
			finalStartDate = dto.getStartDate();
		}
		if(dto.getEndDate() != null) {
			finalEndDate = dto.getEndDate();
		}
		if(!finalRegistrationDeadline.isAfter(LocalDate.now())) {
			throw new IllegalArgumentException("Registration deadline must be in future");
		}
		if(!finalStartDate.isAfter(LocalDate.now())) {
			throw new IllegalArgumentException("Start date must be in future");
		}
		if(!finalEndDate.isAfter(LocalDate.now())) {
			throw new IllegalArgumentException("End date must be in future");
		}
		
//		if(dto.getEndDate().isBefore(dto.getStartDate())) {
//			throw new IllegalArgumentException("End date must be after start date");
//		}
//		if(dto.getRegistrationDeadline().isAfter(dto.getStartDate())) {
//			throw new IllegalArgumentException("Registration deadline must be before start date");
//		}
		return null;
	}

	

}

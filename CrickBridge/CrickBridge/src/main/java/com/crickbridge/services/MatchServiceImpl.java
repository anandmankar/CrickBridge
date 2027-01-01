package com.crickbridge.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.crickbridge.dtos.requestdtos.MatchRequestDto;
import com.crickbridge.dtos.requestdtos.MatchResultRequestDto;
import com.crickbridge.dtos.requestdtos.MatchUpdateRequestDto;
import com.crickbridge.dtos.requestdtos.TossRequestDto;
import com.crickbridge.dtos.responsedtos.MatchResponseDto;
import com.crickbridge.entities.Match;
import com.crickbridge.entities.MatchStatus;
import com.crickbridge.entities.RegistrationStatus;
import com.crickbridge.entities.Team;
import com.crickbridge.entities.Tournament;
import com.crickbridge.entities.User;
import com.crickbridge.entities.Venue;
import com.crickbridge.exceptions.customexception.DuplicateResourceException;
import com.crickbridge.exceptions.customexception.ResourceNotFoundException;
import com.crickbridge.repository.MatchRepo;
import com.crickbridge.repository.TeamRepo;
import com.crickbridge.repository.TournamentRepo;
import com.crickbridge.repository.TournamentTeamRepo;
import com.crickbridge.repository.UserRepo;
import com.crickbridge.repository.VenueRepo;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class MatchServiceImpl implements MatchService {
	
	private final MatchRepo matchRepo;
	private final TournamentRepo tournamentRepo;
	private final TeamRepo teamRepo;
	private final VenueRepo venueRepo;
	private final UserRepo userRepo;
	private final TournamentTeamRepo tournamentTeamRepo;
	
	public MatchServiceImpl(MatchRepo matchRepo, 
							TournamentRepo tournamentRepo, 
							TeamRepo teamRepo, 
							VenueRepo venueRepo,
							UserRepo userRepo, 
							TournamentTeamRepo tournamentTeamRepo) {
		this.matchRepo = matchRepo;
		this.tournamentRepo = tournamentRepo;
		this.teamRepo = teamRepo;
		this.venueRepo = venueRepo;
		this.userRepo = userRepo;
		this.tournamentTeamRepo = tournamentTeamRepo;
	}
	
	public MatchResponseDto createMatch(MatchRequestDto request) {
		
		// validate teams
		if(request.getTeamAId().equals(request.getTeamBId())) {
			throw new IllegalArgumentException("Team A and Team B cannot be the same!!");
		}
		
		// Duplicate match number
		if(matchRepo.existsByTournament_TournamentIdAndMatchNo(request.getTournamentId(), request.getMatchNo())) {
			throw new DuplicateResourceException(
					"Match number already exists in this tournament");
		}
		
		Tournament tournament = tournamentRepo.findById(request.getTournamentId()) 
				.orElseThrow(() -> new ResourceNotFoundException("Tournament not found!!")); //tournament by id
		
		Venue venue = venueRepo.findById(request.getVenueId())
				.orElseThrow(() -> new ResourceNotFoundException("Venue not found")); // venue by id 
		
		Team teamA = teamRepo.findById(request.getTeamAId())
				.orElseThrow(() -> new ResourceNotFoundException("Team A is not found")); // team A is not present
		
		Team teamB = teamRepo.findById(request.getTeamBId()) 
				.orElseThrow(() -> new ResourceNotFoundException("Team B is not found")); // team B
		
		boolean teamAApproved = tournamentTeamRepo.existsByTournament_TournamentIdAndTeam_IdAndStatus(
				tournament.getTournamentId(), 
				teamA.getId(), 
				RegistrationStatus.APPROVED);
		
		if(!teamAApproved) {
			throw new IllegalArgumentException("Team A is not approved for tournament!!");
		}
		
		boolean teamBApproved = tournamentTeamRepo.existsByTournament_TournamentIdAndTeam_IdAndStatus(
				tournament.getTournamentId(), 
				teamA.getId(), 
				RegistrationStatus.APPROVED);
		
		if(!teamBApproved) {
			throw new IllegalArgumentException("Team B is not approved for tournament!!!");
		}
		
		// for scorer
		User scorer = null;
		
		if(request.getScorerId() != null) {
			scorer = userRepo.findById(request.getScorerId())
					.orElseThrow(() -> new ResourceNotFoundException("Scorer not found!!"));
		}
		
		// setting match object
		Match match = new Match();
		
		match.setTournament(tournament);
		match.setVenue(venue);
		match.setTeamA(teamA);
		match.setTeamB(teamB);
		match.setScorer(scorer);
		match.setMatchNo(request.getMatchNo());
		match.setMatchDate(request.getMatchDate());
		match.setGroupName(request.getGroupName());
		match.setMatchStatus(MatchStatus.SCHEDULED);
		
		Match savedMatch = matchRepo.save(match);
		
		// temp
		return mapToResponse(savedMatch);
	}
	
	private MatchResponseDto mapToResponse(Match match) {
		MatchResponseDto dto = new MatchResponseDto();
		
		dto.setMatchId(match.getMatchId());
		
		// Tournament
		dto.setTournamentId(match.getTournament().getTournamentId());
		dto.setTournamentName(match.getTournament().getTournamentName());
		
		// Venue details
		dto.setVenueId(match.getVenue().getVenueId());
		dto.setVenueName(match.getVenue().getVenueName());
		
		// Team A 
		dto.setTeamAId(match.getTeamA().getId());
		dto.setTeamAName(match.getTeamA().getTeamName());
		
		// Team B 
		dto.setTeamBId(match.getTeamB().getId());
		dto.setTeamBName(match.getTeamB().getTeamName());
		
//		----------------------SCORER-----------------
		if(match.getScorer() != null) {
			dto.setScorerId(match.getScorer().getId());
			dto.setScorereName(match.getScorer().getUserFirstName() + " " +
								match.getScorer().getUserLastName());
		}
		
//		---------------------Toss Winner--------------
		if(match.getTossWinner() != null) {
			dto.setTossWinnerTeamId(match.getTossWinner().getId());
			dto.setTossWinnerTeamName(match.getTossWinner().getTeamName());
		}
		
//		--------------------Match Winner--------------
		if(match.getMatchWinner() != null) {
			dto.setMatchWinnerId(match.getMatchWinner().getId());
			dto.setMatchWinnerName(match.getMatchWinner().getTeamName());
		}
		
//		private Integer matchNo;
//		private String groupName;
		dto.setMatchNo(match.getMatchNo());
		dto.setGroupName(match.getGroupName());
		
//		private LocalDateTime matchDate;
		dto.setMatchDate(match.getMatchDate());
		
//		private MatchStatus matchStatus;
		dto.setMatchStatus(match.getMatchStatus());
		
//		private TossDecision tossDecision;
		dto.setTossDecision(match.getTossDecision());
		
//		private String resultSummary;
		dto.setResultSummary(match.getResultSummary());
		
		return dto;
	}
	
	@Override
	public MatchResponseDto getMatchById(Long matchId) {
		Match match = matchRepo.findById(matchId)
				.orElseThrow(() -> new ResourceNotFoundException(
						"Match not found with Id: " + matchId));
		
		return mapToResponse(match);
	}
	
	@Override
	public List<MatchResponseDto> getAllMatches() {
		List<Match> matches = matchRepo.findAll();
		
		return matches.stream()
				.map(this::mapToResponse)
				.toList();
	}
	
	@Override
	public MatchResponseDto updateMatch(Long matchId, MatchUpdateRequestDto request) {
		
		// finding match
		Match match = matchRepo.findById(matchId)
				.orElseThrow(() -> new ResourceNotFoundException(
						"Match not found with id: " + matchId));
		
		if(match.getMatchStatus() != MatchStatus.SCHEDULED) {
			throw new IllegalArgumentException("Only scheduled matches can be updated!!!");
		}
		
		if(request.getTeamAId().equals(request.getTeamBId())) {
			throw new IllegalArgumentException("Team A and Team B cannot be same!!!");
		}
		
		Venue venue = venueRepo.findById(request.getVenueId())
				.orElseThrow(() -> new ResourceNotFoundException("Venue not found!!"));
		
		Team teamA = teamRepo.findById(request.getTeamAId())
				.orElseThrow(() -> new ResourceNotFoundException("Team A not found!!!"));
		
		Team teamB = teamRepo.findById(request.getTeamBId())
				.orElseThrow(() -> new ResourceNotFoundException("Team B not found!!!"));
		
		boolean temaAApproved = tournamentTeamRepo.existsByTournament_TournamentIdAndTeam_IdAndStatus(
				match.getTournament().getTournamentId(), 
				teamA.getId(), 
				RegistrationStatus.APPROVED);
		
		if(!temaAApproved) {
			throw new IllegalArgumentException("Team A is not approved for this tournament!!!");
		}
		
		boolean teamBApproved = tournamentTeamRepo.existsByTournament_TournamentIdAndTeam_IdAndStatus(
				match.getTournament().getTournamentId(), 
				teamB.getId(), 
				RegistrationStatus.APPROVED);
		
		if(!teamBApproved) {
			throw new IllegalArgumentException("Team B is not approved for this tournament!!!");
		}
		
		User scorer = null;
		
		if(request.getScorerId() != null) {
			scorer = userRepo.findById(request.getScorerId())
					.orElseThrow(() -> new ResourceNotFoundException(
							"Scorer n-ot found!!"));
		}
		
		match.setVenue(venue);
		match.setTeamA(teamA);
		match.setTeamB(teamB);
		match.setScorer(scorer);
		match.setMatchDate(request.getMatchDate());
		match.setGroupName(request.getGroupName());
		
		Match updatedMatch = matchRepo.save(match);
		
		return mapToResponse(updatedMatch);
	}
	
	@Override
	public void deleteMatch(Long matchId) {
		Match match = matchRepo.findById(matchId)
				.orElseThrow(() -> new ResourceNotFoundException(
						"Match not found with Id: " + matchId));
		
		if(match.getMatchStatus() != MatchStatus.SCHEDULED) {
			throw new IllegalArgumentException("Only scheduled matches can be deleted!!!");
		}
		
		matchRepo.delete(match);
	}
	
	// Dynamic filtering can be implemented
	// We can create common dynamic filtering API 
	// but for now multiple endpoints karenge
	// for simple implementation ke liye
	
	@Override
	public List<MatchResponseDto> getMatchesByTournament(Long tournamentId) {
		if(!tournamentRepo.existsById(tournamentId)) {
			throw new ResourceNotFoundException(
					"Tournament not found with Id: " + tournamentId);
		}
		
		List<Match> matches = matchRepo.findByTournament_TournamentId(tournamentId);
		
		return matches.stream()
						.map(this:: mapToResponse)
						.toList();
	}
	
	@Override
	public List<MatchResponseDto> getMatchesByVenue(Long venueId) {
		if(!venueRepo.existsById(venueId)) {
			throw new ResourceNotFoundException(
					"Venue not found with Id: " + venueId);
		}
		
		List<Match> matches = matchRepo.findByVenue_VenueId(venueId);
		
		return matches.stream()
					.map(this:: mapToResponse)
					.toList();
	}
	
	@Override
	public List<MatchResponseDto> getMatchesByTeam(Long teamId) {
		if(!teamRepo.existsById(teamId)) {
			throw new ResourceNotFoundException(
					"Team not found with Id: " + teamId);
		}
		
		List<Match> matches = matchRepo.findByTeamA_IdOrTeamB_Id(teamId, teamId);
		
		return matches.stream()
				.map(this:: mapToResponse)
				.toList();
	}
	
	
	@Override
	public List<MatchResponseDto> getMatchesByScorer(Long userId) {
		if(!userRepo.existsById(userId)) {
			throw new ResourceNotFoundException(
					"User not found with Id: " + userId);
		}
		
		
		List<Match> matches = matchRepo.findByScorer_Id(userId);
		
		return matches.stream()
				.map(this:: mapToResponse)
				.toList();
	}
	
	@Override
	public List<MatchResponseDto> getMatchesByStatus(MatchStatus status) {
		if(status == null) {
			throw new IllegalArgumentException("Match status cannot be null");
		}
		
		List<Match> matches = matchRepo.findByMatchStatus(status);
		
		return matches.stream()
				.map(this:: mapToResponse)
				.toList();
	}
	
	@Override
	public MatchResponseDto updateMatchStatus(Long matchId, MatchStatus matchStatus) {
		Match match = matchRepo.findById(matchId)
				.orElseThrow(() -> new ResourceNotFoundException(
						"Match not found with Id: " + matchId));
		
		if(matchStatus == null) {
			throw new IllegalArgumentException("Match status cannot be null!!!");
		}
		
		//status transition validation
		MatchStatus currentStatus = match.getMatchStatus();
		
		boolean validTransition = false;
		
		if(currentStatus == matchStatus.SCHEDULED && 
				(matchStatus == matchStatus.LIVE || matchStatus == matchStatus.CANCELLED)) {
			validTransition = true;
		}
		
		if(currentStatus == matchStatus.LIVE &&
				(matchStatus == matchStatus.COMPLETED || matchStatus == matchStatus.ABANDONED)) {
			validTransition = true;
		}
		
		if(!validTransition) {
			throw new IllegalArgumentException("Invalid match status transition from " 
					+ currentStatus + " to " + matchStatus);
		}
		
		match.setMatchStatus(matchStatus);
		
		Match updatedMatch = matchRepo.save(match);
		
		return mapToResponse(updatedMatch);
	}
	
	@Override
	public MatchResponseDto recordToss(Long matchId, TossRequestDto request) {
		Match match = matchRepo.findById(matchId)
				.orElseThrow(() -> new ResourceNotFoundException(
						"Match not found with id: " + matchId));
		
		if(match.getMatchStatus() != MatchStatus.SCHEDULED) {
			throw new IllegalArgumentException(
					"Toss can only be recorded for scheduled matches!!!");
		}
		
		if(match.getTossWinner() != null || match.getTossDecision() != null) {
			throw new IllegalArgumentException(
					"Toss details are already recorded!!!");
		}
		
		Team tossWinner = teamRepo.findById(request.getTossWinnerTeamId())
				.orElseThrow(() -> new ResourceNotFoundException(
						"Toss winner team not found!!!"));
		
		boolean validTeam = 
				tossWinner.getId().equals(match.getTeamA().getId()) ||
				tossWinner.getId().equals(match.getTeamB().getId());
		
		if(!validTeam) {
			throw new IllegalArgumentException("Toss winner must be Team A or Team B!!");
		}
		
		if(request.getTossDecision() == null) {
			throw new IllegalArgumentException("Toss decision is required!!");
		}
		
		match.setTossWinner(tossWinner);
		match.setTossDecision(request.getTossDecision());
		
		Match updatedMatch = matchRepo.save(match);
		
		return mapToResponse(updatedMatch);
		
	}
	
	@Override
	public MatchResponseDto recordResult(Long matchId, MatchResultRequestDto request) {
		Match match = matchRepo.findById(matchId)
				.orElseThrow(() -> new ResourceNotFoundException("Match not found with Id: " + matchId));
		
		if(match.getMatchStatus() != MatchStatus.COMPLETED) {
			throw new IllegalArgumentException("Result can only recorded for completed matches!!");
		}
		
		Team winner = teamRepo.findById(request.getWinnerTeamId())
				.orElseThrow(() -> new IllegalArgumentException("Winner team not found!!"));
		
		boolean validWinner = 
				winner.getId().equals(match.getTeamA().getId()) ||
				winner.getId().equals(match.getTeamB().getId());
		
		if(!validWinner) {
			throw new IllegalArgumentException("Winner must be Team A or Team B");
		}
		
		if(request.getResultSummary() == null || request.getResultSummary().isBlank()) {
			throw new IllegalArgumentException("Result summary cannot be empty!!");
		}
		
		match.setMatchWinner(winner);
		match.setResultSummary(request.getResultSummary());
		
		Match updatedMatch = matchRepo.save(match);
		
		return mapToResponse(updatedMatch);
	}
}
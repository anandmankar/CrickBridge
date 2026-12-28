package com.crickbridge.dtos.responsedtos;

import java.time.LocalDate;

import com.crickbridge.entities.RegistrationStatus;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class TournamentTeamResponseDto {
	private Long tournamentId;
	private String tournamentName;
	
	private Long teamId;
	private String teamName;
	private Long captainId;
	private String captainName;
    private LocalDate registrationDate;

	private RegistrationStatus status;
}

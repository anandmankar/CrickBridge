package com.crickbridge.dtos.requestdtos;

import java.time.LocalDate;

import com.crickbridge.entities.BallType;
import com.crickbridge.entities.TournamentFormat;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TournamentPatchDto {
	private String tournamentName;
	
	private String description;
	
	private TournamentFormat format;
	
	private BallType ballType;

	private Integer overPerInning;

	private LocalDate startDate;

	private LocalDate endDate;

	private LocalDate registrationDeadline;

	private Double entryFee;

	private Double prize;
}

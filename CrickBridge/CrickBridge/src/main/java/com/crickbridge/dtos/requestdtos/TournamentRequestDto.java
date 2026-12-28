package com.crickbridge.dtos.requestdtos;

import java.time.LocalDate;

import com.crickbridge.entities.BallType;
import com.crickbridge.entities.TournamentFormat;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TournamentRequestDto {
	@NotNull
	private Long organizerId;
	@NotBlank
	@Size(min = 3 , max = 75)
	private String tournamentName;
	@NotBlank
	private String description;
	@NotNull
	private TournamentFormat format;
	@NotNull
	private BallType ballType;
	@NotNull
	@Min(1)
	private Integer overPerInning;
	@NotNull
	@Future
	private LocalDate startDate;
	@NotNull
	@Future
	private LocalDate endDate;
	@NotNull
	@Future
	private LocalDate registrationDeadline;
	@NotNull
	@DecimalMin("0.0")
	private Double entryFee;
	@NotNull
	@DecimalMin("0.0")
	private Double prize;
}

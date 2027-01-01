package com.crickbridge.dtos.requestdtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MatchResultRequestDto {
	@NotNull(message = "Winner team Id is required!!")
	private Long winnerTeamId;
	
	@NotBlank(message = "Result summary is required!!")
	private String resultSummary;
}

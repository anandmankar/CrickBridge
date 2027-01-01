package com.crickbridge.dtos.requestdtos;

import com.crickbridge.entities.TossDecision;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TossRequestDto {
	
	@NotNull(message = "Toss winner team Id is required!!")
	private Long tossWinnerTeamId;
	
	@NotNull(message = "Toss decision is required!!")
	private TossDecision tossDecision;
	
}

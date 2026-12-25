package com.crickbridge.dtos.requestdtos;

import java.time.LocalDate;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class TeamPlayerRequestDto {
    
	@NotNull
	private Long teamId;
	@NotNull
	private Long playerId;
	@NotNull
	private Integer jerseyNumber;
	@NotNull
	private LocalDate joiningDate;
}

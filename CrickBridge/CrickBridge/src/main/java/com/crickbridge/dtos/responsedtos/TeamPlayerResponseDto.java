package com.crickbridge.dtos.responsedtos;

import java.time.LocalDate;

import com.crickbridge.entities.Status;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class TeamPlayerResponseDto {
	    private Long teamId;
	    private String teamName;

	    private Long playerId;
	    private String playerName;

	    private Integer jerseyNumber;
	    private LocalDate joiningDate;
	    private LocalDate leftDate;
	    private Status status;
}

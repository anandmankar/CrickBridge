package com.crickbridge.dtos.requestdtos;

import java.time.LocalDateTime;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MatchUpdateRequestDto {
	
	// tournament and match not change 
	
	@NotNull(message = "Venue Id is required!!")
	private Long venueId;
	
	@NotNull(message = "Team A Id is required!!")
	private Long teamAId;
	
	@NotNull(message = "Team B Id is required!!")
	private Long teamBId;
	
	private Long scorerId;
	
	@NotNull(message = "Match date required!!")
	private LocalDateTime matchDate;
	
	private String groupName;
}

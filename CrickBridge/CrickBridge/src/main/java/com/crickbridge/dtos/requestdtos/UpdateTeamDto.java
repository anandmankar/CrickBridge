package com.crickbridge.dtos.requestdtos;

import com.crickbridge.entities.Status;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UpdateTeamDto {
	
	private String teamName;

	private String teamCity;
	
	private String teamDecs;
	
	private Status status;
	
	private Long captainId;
}

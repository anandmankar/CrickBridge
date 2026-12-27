package com.crickbridge.dtos.responsedtos;

import com.crickbridge.entities.Status;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TeamResponseDto {
    private Long id;
	
	private String teamName;
	
	private String teamCity;
	
	private String teamDecs;

	private Status status;
	
	private PlayerResponseDto captain;
}

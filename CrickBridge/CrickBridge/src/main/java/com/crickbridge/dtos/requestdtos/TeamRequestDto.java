package com.crickbridge.dtos.requestdtos;

import com.crickbridge.entities.Status;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class TeamRequestDto {
	@NotBlank
	@Size(min = 10 ,max = 50)
	private String teamName;
	@NotBlank
	private String teamCity;
	
	private String teamDecs;
	
	private Status status;
	
	private Long captainId;
}

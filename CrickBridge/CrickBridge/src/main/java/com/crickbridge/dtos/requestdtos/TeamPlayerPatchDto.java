package com.crickbridge.dtos.requestdtos;

import java.time.LocalDate;

import com.crickbridge.entities.Status;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TeamPlayerPatchDto {
	
	private Integer jerseyNumber;
	
	private LocalDate leftDate;
	
	private Status status;
}

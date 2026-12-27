package com.crickbridge.dtos.responsedtos;

import com.crickbridge.entities.BattingStyle;
import com.crickbridge.entities.BowlingStyle;
import com.crickbridge.entities.PlayerRole;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PlayerResponseDto {
	private Long id;	
	
	private UserResponseDto user;
	
	private BattingStyle battingStyle;

	private BowlingStyle bowlingStyle;
	
	private PlayerRole playerRole;
}

package com.crickbridge.dtos.requestdtos;

import com.crickbridge.entities.BattingStyle;
import com.crickbridge.entities.BowlingStyle;
import com.crickbridge.entities.PlayerRole;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UpdatePlayer {
	private BattingStyle battingStyle;
	private BowlingStyle bowlingStyle;
	private PlayerRole playerRole;
	
}

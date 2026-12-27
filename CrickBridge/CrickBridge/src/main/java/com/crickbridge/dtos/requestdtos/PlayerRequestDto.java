package com.crickbridge.dtos.requestdtos;

import com.crickbridge.entities.BattingStyle;
import com.crickbridge.entities.BowlingStyle;
import com.crickbridge.entities.PlayerRole;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PlayerRequestDto {
	@NotNull
	private BattingStyle battingStyle;
	@NotNull
	private BowlingStyle bowlingStyle;
	@NotNull
	private PlayerRole playerRole;
}

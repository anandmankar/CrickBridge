package com.crickbridge.entities;

import java.io.Serializable;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@EqualsAndHashCode
@NoArgsConstructor
public class CompositeTournamentTeam implements Serializable{
	private Long tournament;
	private Long team;
}

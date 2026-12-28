package com.crickbridge.entities;

import java.io.Serializable;

import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@EqualsAndHashCode
@AllArgsConstructor
public class CompositeTournamentTeam implements Serializable{
	private Long tournament;
	private Long team;
}

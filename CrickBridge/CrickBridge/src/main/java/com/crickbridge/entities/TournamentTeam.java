package com.crickbridge.entities;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
@IdClass(CompositeTournamentTeam.class)
@Table(name="tournament_teams")
public class TournamentTeam extends BaseAuditEntity {
	@Id
	@ManyToOne
	@JoinColumn(name="tournament_id",nullable=false)
	private Tournament tournament;
	
	@Id
	@ManyToOne
	@JoinColumn(name="team_id",nullable=false)
	private Team team;
	
	@Column(name = "registration_date",nullable = false)
	private LocalDate registrationDate;
	
	@Column
	@Enumerated(EnumType.STRING)
	private RegistrationStatus status;
}

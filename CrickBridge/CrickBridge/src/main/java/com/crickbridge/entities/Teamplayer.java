package com.crickbridge.entities;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name="team_player",
//uniqueConstraints for the composite unique constraint;
uniqueConstraints = {@UniqueConstraint(columnNames= {"team_id","jersey_number"})})
@IdClass(CompositeTeamPlayer.class)
public class Teamplayer extends BaseAuditEntity {
	@Id
	@JoinColumn(name="team_id",nullable = false)
	@ManyToOne(fetch = FetchType.LAZY)
	private Team team;
	
	@Id
	@JoinColumn(name="player_id",nullable=false)
	@ManyToOne(fetch = FetchType.LAZY)
	private Player player;
	
	@Column(name="jersey_number", nullable = false)
	private Integer jerseyNumber;
	
	@Column(name = "joining_date", nullable = false)
	private LocalDate joiningDate;
	
	@Column(name = "left_date")
	private LocalDate leftDate;
	
	@Enumerated(EnumType.STRING)
	private Status status;
}

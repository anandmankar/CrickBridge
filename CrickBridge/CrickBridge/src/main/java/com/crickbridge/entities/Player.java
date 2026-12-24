package com.crickbridge.entities;

import jakarta.annotation.Nonnull;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.MapsId;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Table(name="player")
@Entity
public class Player extends BaseAuditEntity {
	@Id
	@Column(name="player_id")
	private Long id;
	
	@OneToOne
	@MapsId
	@JoinColumn(name="player_id",nullable = false)
	private User user;
	
	@Nonnull
	@Enumerated(EnumType.STRING)
	@Column(name="batting_style")
	private BattingStyle battingStyle;
	@Nonnull
	@Enumerated(EnumType.STRING)
	@Column(name="bowling_style")
	private BowlingStyle bawlingStyle;
	@Nonnull
	@Enumerated(EnumType.STRING)
	@Column(name="player_role")
	private PlayerRole playerRole;
	
	
}

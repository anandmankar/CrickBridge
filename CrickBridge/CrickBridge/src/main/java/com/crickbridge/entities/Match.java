package com.crickbridge.entities;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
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
@Table(name = "matches",uniqueConstraints = {@UniqueConstraint(columnNames = {"tournament_id","match_no"})})

public class Match extends BaseAuditEntity{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long matchId;
	
	@ManyToOne
	@JoinColumn(name="tournament_id",nullable = false)
	private Tournament tournament;
	
	@ManyToOne
	@JoinColumn(name="venue_id",nullable=false)
	private Venue venue;
	
	@ManyToOne
	@JoinColumn(name="team_a_id",nullable=false)
	private Team teamA;
	
	@ManyToOne
	@JoinColumn(name="team_b_id",nullable = false)
	private Team teamB;
	
	@ManyToOne
	@JoinColumn(name="scorer_id")
	private User scorer;
	
	@ManyToOne
	@JoinColumn(name="toss_winner_team_id")
	private Team tossWinner;
	
	@ManyToOne
	@JoinColumn(name="match_winner_team_id")
	private Team matchWinner;
	
	@Column(name = "group_name")
	private String groupName;
	
	@Column(name="match_no",nullable = false)
	private Integer matchNo;
	
	@Column(name="match_date",nullable = false)
	private LocalDateTime matchDate;
	
	@Enumerated(EnumType.STRING)
	@Column(name="match_status",nullable = false)
	private MatchStatus matchStatus;
	
	@Enumerated(EnumType.STRING)
	@Column(name="toss_decision")
	private TossDecision tossDecision;
	
	@Column(name = "result_summary",columnDefinition = "TEXT")
	private String resultSummary;
}

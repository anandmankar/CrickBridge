package com.crickbridge.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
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
@Table(name = "ball_deliveries",
uniqueConstraints = {
		@UniqueConstraint(
				columnNames = {
						"match_id",
						"innings_number",
						"over_number",
						"delivery_number"
				})
})

public class BallDelivery extends BaseAuditEntity{
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "delivery_id")
	private Long deliveryId;
	
	@ManyToOne(fetch = FetchType.LAZY) 
	@JoinColumn(name = "match_id", nullable = false)
	private Match match;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "team_id", nullable = false)
	private Team team;
	
	@Column(name = "inning_no", nullable = false)
	private Integer inningNo;
	
	@Column(name = "over_number", nullable = false)
	private Integer overNumber;
	
	@Column(name = "delivery_number", nullable = false)
	private Integer deliveryNumber;
	
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "striker_id", nullable = false)
	private Player striker;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "non_striker_id", nullable = false)
	private Player nonStriker;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "bowler_id", nullable = false)
	private Player bowler;
	
	// start from zero (0) --> Batsman score
	@Column(name = "runs_of_bat", nullable = false)
	private Integer runsOffBat = 0;
	
	// wides, noballs, etc
	@Column(name = "extra_runs", nullable = false)
	private Integer extraRuns;
	
	// Total count added to the team score
	@Column(name = "total_runs", nullable = false)
	private Integer totalRuns = 0;
	
	@Enumerated(EnumType.STRING)
	@Column(name = "extra_type")
	private ExtraType extraType;
	
	@Enumerated(EnumType.STRING)
	@Column(name = "wicket_type")
	private WicketType wicketType;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "dismissed_player", nullable = false)
	private Player dismissedPlayer;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "fielder_name", nullable = false)
	private Player fielder;
	 
	@Column(name = "is_free_hit", nullable = false)
	private Boolean freeHit = false; // by default false;	
}

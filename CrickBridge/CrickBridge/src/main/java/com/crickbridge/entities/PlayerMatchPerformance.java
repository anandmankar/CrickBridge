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
@Table(name = "player_match_performance",
		uniqueConstraints = {
				@UniqueConstraint(columnNames = {"match_id", "player_id", "innings_no"})
		})
public class PlayerMatchPerformance extends BaseAuditEntity{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "performance_id")
	private Long performanceId;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "match_id", nullable = false)
	private Match match;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "player_id", nullable = false)
	private Player player;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "team_id", nullable = false)
	private Team team;
	
	@Column(name = "innings_no", nullable = false)
	private Integer inningsNo;
	
	@Column(name = "did_bat", nullable = false)
    private Boolean didBat = false;

    @Column(name = "runs_scored", nullable = false)
    private Integer runsScored = 0;

    @Column(name = "balls_faced", nullable = false)
    private Integer ballsFaced = 0;

    @Column(name = "fours", nullable = false)
    private Integer fours = 0;

    @Column(name = "sixes", nullable = false)
    private Integer sixes = 0;

    @Column(name = "is_not_out")
    private Boolean notOut = false;

    @Enumerated(EnumType.STRING)
    @Column(name = "wicket_type")
    private WicketType wicketType;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "dismissed_by_player_id")
    private Player dismissedBy;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "fielder_player_id")
    private Player fielder;

    @Column(name = "did_bowl", nullable = false)
    private Boolean didBowl = false;

    @Column(name = "balls_bowled", nullable = false)
    private Integer ballsBowled = 0;

    @Column(name = "maidens", nullable = false)
    private Integer maidens = 0;

    @Column(name = "runs_conceded", nullable = false)
    private Integer runsConceded = 0;

    @Column(name = "wickets", nullable = false)
    private Integer wickets = 0;

    @Column(name = "wides", nullable = false)
    private Integer wides = 0;

    @Column(name = "no_balls", nullable = false)
    private Integer noBalls = 0;
}

package com.crickbridge.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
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
@IdClass(CompositeMatchScore.class)
@Entity
@Table(name="match_scores")
public class MatchScore extends BaseAuditEntity{
	@Id
	@ManyToOne
	@JoinColumn(name="match_id",nullable = false)
	private Match match;
	
	@Id
	@Column(name = "innings_no",nullable = false)
	private Integer inningNo;
	
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "team_id",nullable = false)
	private Team team;
	
	@Column(name = "total_runs",nullable = false,columnDefinition = "INT DEFAULT 0")
	private Integer totalRun;
	
	@Column(name = "wickets",nullable = false,columnDefinition = "INT DEFAULT 0")
	private Integer wicketFall;
	
	// Integer is okay here don't need to include map
	@Column(name = "legel_balls",nullable = false,columnDefinition = "INT DEFAULT 0")
//	private Map<String, Integer> legelBall;
	private Integer legelBall;   // --> Ye sahi rahega instead of map making its complicated
	
	//Don't need json mapping bcoz extras are type of Integer
//	@JdbcTypeCode(SqlTypes.JSON)
//	@Column(columnDefinition = "JSON")
	@Column(name = "extras", nullable = false, columnDefinition = "INT DEFAULT 0")  // It would be better here 
	private Integer extras;
}

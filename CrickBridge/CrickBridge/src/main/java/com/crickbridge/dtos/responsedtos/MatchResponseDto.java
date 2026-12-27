package com.crickbridge.dtos.responsedtos;

import java.time.LocalDateTime;

import com.crickbridge.entities.MatchStatus;
import com.crickbridge.entities.TossDecision;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MatchResponseDto {
	public Long matchId;
	
	private Long tournamentId;
	private String tournamentName;
	
	private Long venueId;
	private String venueName;
	
	private Long teamAId;
	private String teamAName;
	
	private Long teamBId;
	private String teamBName;
	
	private Long scorerId;
	private String scorereName;
	
	private Long tossWinnerTeamId;
	private String tossWinnerTeamName;
	
	private Long matchWinnerId;
	private String matchWinnerName;
	
	private Integer matchNo;
	private String groupName;
	
	private LocalDateTime matchDate;
	
	private MatchStatus matchStatus;
	private TossDecision tossDecision;
	
	private String resultSummary;
}

package com.crickbridge.entities;

import java.time.LocalDate;

import jakarta.annotation.Nonnull;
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
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter@Setter
@NoArgsConstructor
@Table(name="tournaments")
public class Tournament extends BaseAuditEntity{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "tournament_id")
	private Long tournamentId;
	@ManyToOne
	@Nonnull
	@JoinColumn(name="organizer_id")
	private User organizer;
	@Column(name="tournament_name",nullable=false,length = 75)
	private String tournamentName;
	@Column(columnDefinition = "TEXT")
	//columnDefinition = "TEXT" is used for the longer text, where as the VARCHAR imposes limit on the text characters.
	private String description;
	@Enumerated(EnumType.STRING)
	@Column
	private TournamentFormat format;
	@Enumerated(EnumType.STRING)
	@Column
	private BallType ballType;
	@Column(name="over_per_inning")
	private Integer overPerInning;
	@Column(name="start_date")
	private LocalDate startDate;
	@Column(name="end_date")
	private LocalDate endDate;
	@Column(name="registration_deadline" , nullable = false)
	private LocalDate registrationDeadline;
//	@Column(name = "entry_fee", precision = 10, scale = 2)
//	private BigDecimal entryFee = BigDecimal.ZERO;
//	Big decimal is for non floating point precision error
	@Column(name = "entry_fee")
	private Double entryFee;
	@Column
	private Double prize;
	@Enumerated(EnumType.STRING)
	private TournamentStatus status;
	
}

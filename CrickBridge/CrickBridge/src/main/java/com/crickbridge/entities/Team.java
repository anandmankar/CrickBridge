package com.crickbridge.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name="team")
public class Team extends BaseAuditEntity{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="team_id")
	private Long id;
	
	@Column(name="team_name",nullable = false,length = 50,unique = true)
	private String teamName;
	
	@Column(name = "team_city")
	private String teamCity;
	
	@Column(name="team_description",columnDefinition = "TEXT")
	@Lob
	private String teamDecs;
	
	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private Status status;
	
	@ManyToOne
	@JoinColumn(name="captain_user_id",nullable = false)
	private Player captain;
}

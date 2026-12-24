package com.crickbridge.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@NoArgsConstructor
@Setter
@Entity
@Table(name = "venues")
public class Venue extends BaseAuditEntity{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="venue_id")
	private Long venueId;
	
	@Column(name = "venue_name",nullable = false)
	private String venueName;
	
	@Column(name="venue_address",nullable = false)
	private String venueAddress;
	
	@Column(name = "venue_city",nullable=false,length = 100)
	private String venueCity;
	
	@Enumerated(EnumType.STRING)
	@Column(name = "ground_type",nullable = false)
	private GroundType groundType;
}

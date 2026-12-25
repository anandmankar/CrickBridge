package com.crickbridge.dtos.responsedtos;

import com.crickbridge.entities.GroundType;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class VenueResponseDto {
	private Long venueId;
	private String venueName;
	private String venueAddress;
	private String venueCity;
	private GroundType groundType;
}

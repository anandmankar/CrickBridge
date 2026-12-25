package com.crickbridge.dtos.requestdtos;

import com.crickbridge.entities.GroundType;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class VenueRequestDto {
	
	@NotBlank(message = "Venue name is required!!")
	private String venueName;
	
	@NotBlank(message = "Venue address is required!!")
	private String venueAddress;
	
	@NotBlank(message = "Venue city is required!!")
	private String venueCity;
	
	@NotNull(message = "Ground type is required!!")
	private GroundType groundType;
}

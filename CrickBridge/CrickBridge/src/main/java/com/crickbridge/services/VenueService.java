package com.crickbridge.services;

import java.util.List;

import com.crickbridge.dtos.requestdtos.VenueRequestDto;
import com.crickbridge.dtos.responsedtos.VenueResponseDto;
import com.crickbridge.entities.GroundType;

public interface VenueService {
	VenueResponseDto createVenue(VenueRequestDto request);
	
	VenueResponseDto getVenueById(Long venueId);
	
	List<VenueResponseDto> getAllVenues();
	
	VenueResponseDto updateVenue(Long venueId, VenueRequestDto request);
	
	void deleteVenue(Long venueId);
	
	List<VenueResponseDto> getVenuesByCity(String city);
	
	List<VenueResponseDto> getVenuesByGroundType(GroundType groundType);
	
	List<VenueResponseDto> searchVenuesByName(String name);
}

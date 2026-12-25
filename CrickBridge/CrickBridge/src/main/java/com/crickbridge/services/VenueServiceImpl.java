package com.crickbridge.services;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.crickbridge.dtos.requestdtos.VenueRequestDto;
import com.crickbridge.dtos.responsedtos.VenueResponseDto;
import com.crickbridge.entities.GroundType;
import com.crickbridge.entities.Venue;
import com.crickbridge.exceptions.customexception.DuplicateResourceException;
import com.crickbridge.exceptions.customexception.ResourceNotFoundException;
import com.crickbridge.repository.VenueRepo;

@Service
public class VenueServiceImpl implements VenueService {
	
	private final VenueRepo venueRepo;
	private final ModelMapper modelMapper;
	
	public VenueServiceImpl(VenueRepo venueRepo, ModelMapper modelMapper) {
		super();
		this.venueRepo = venueRepo;
		this.modelMapper = modelMapper;
	}

	@Override
	public VenueResponseDto createVenue(VenueRequestDto request) {
		String name = request.getVenueName().trim();
		String city = request.getVenueCity().trim();
		String address = request.getVenueAddress().trim();
		
		if(venueRepo.existsByVenueNameIgnoreCaseAndVenueCityIgnoreCase(name, city)) {
			throw new DuplicateResourceException("Venue already exists int this city");
		}
		
		Venue venue = new Venue();
		
		venue.setVenueName(name);
		venue.setVenueCity(city);
		venue.setVenueAddress(address);
		venue.setGroundType(request.getGroundType());
		
		System.out.println("Ground Type from DTO: " + request.getGroundType());
	    System.out.println("Ground Type in Entity: " + venue.getGroundType());
	    
		Venue savedVenue = venueRepo.save(venue);
		
		return modelMapper.map(savedVenue, VenueResponseDto.class);
	}
	
	@Override
	@Transactional(readOnly = true)
	public VenueResponseDto getVenueById(Long venueId) {
		Venue venue = venueRepo.findById(venueId).orElseThrow(() ->
		new ResourceNotFoundException("Venue not found with Id: " + venueId));
		
		return modelMapper.map(venue, VenueResponseDto.class);
	}
	
	@Override
	@Transactional(readOnly = true)
	public List<VenueResponseDto> getAllVenues() {
		return venueRepo.findAll().stream()
				.map(venueRepo -> modelMapper.map(venueRepo, VenueResponseDto.class))
				.toList();
	}
	
	@Override
	public VenueResponseDto updateVenue(Long venueId, VenueRequestDto request) {
		
		Venue existingVenue = venueRepo.findById(venueId).orElseThrow(() ->
		new ResourceNotFoundException("Venue not found with Id: " + venueId));
		
		String name = request.getVenueName().trim();
		String city = request.getVenueCity().trim();
	
		boolean duplicate = venueRepo.existsByVenueNameIgnoreCaseAndVenueCityIgnoreCase(name, city);
		
		boolean sameVenue = existingVenue.getVenueName().equalsIgnoreCase(name) 
				&& existingVenue.getVenueCity().equalsIgnoreCase(city);
		
		if(duplicate && !sameVenue) {
			throw new DuplicateResourceException("Other venue with this name already exists in this city");
		}
		
		existingVenue.setVenueName(name);
		existingVenue.setVenueCity(city);
		existingVenue.setVenueAddress(request.getVenueAddress().trim());
		existingVenue.setGroundType(request.getGroundType());
		Venue updateVenue = venueRepo.save(existingVenue);
		
		return modelMapper.map(updateVenue, VenueResponseDto.class);
		
	}
	
	@Override
	public void deleteVenue(Long venueId) {
		Venue venue = venueRepo.findById(venueId).orElseThrow(() -> new ResourceNotFoundException("Venue not found with Id: " + venueId));
		
		venueRepo.delete(venue);
	}
	
	@Override
	@Transactional(readOnly = true)
	public List<VenueResponseDto> getVenuesByCity(String city) {
		return venueRepo.findByVenueCityIgnoreCase(city.trim())
				.stream()
				.map(venue -> modelMapper.map(venue, VenueResponseDto.class))
				.toList();
	}
	
	@Override
	@Transactional(readOnly = true)
	public List<VenueResponseDto> getVenuesByGroundType(GroundType groundType) {
		return venueRepo.findByGroundType(groundType)
				.stream()
				.map(venue -> modelMapper.map(venue, VenueResponseDto.class))
				.toList();
	}
	
	@Override
	@Transactional(readOnly = true)
	public List<VenueResponseDto> searchVenuesByName(String name) {
		return venueRepo.findByVenueNameContainingIgnoreCase(name.trim())
				.stream()
				.map(venue -> modelMapper.map(venue, VenueResponseDto.class))
				.toList();
	}
	
	
}

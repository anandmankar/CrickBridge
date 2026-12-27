package com.crickbridge.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.crickbridge.dtos.requestdtos.VenueRequestDto;
import com.crickbridge.dtos.responsedtos.VenueResponseDto;
import com.crickbridge.entities.GroundType;
import com.crickbridge.services.VenueService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/venues")
@RequiredArgsConstructor
public class VenueController {
	
	private final VenueService venueService;
	
	// Post --> Create Venue
	@PostMapping
	public ResponseEntity<VenueResponseDto> createVenue(@Valid @RequestBody
			VenueRequestDto request) {
		return ResponseEntity.status(HttpStatus.CREATED).body(
				venueService.createVenue(request));
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<VenueResponseDto> getVenueById(
			@PathVariable("id") Long id) {
		return ResponseEntity.ok(venueService.getVenueById(id));
	}
	
	@GetMapping
	public ResponseEntity<List<VenueResponseDto>> getAllVenues() {
		return ResponseEntity.ok(venueService.getAllVenues());
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<VenueResponseDto> updateVenue(
			@PathVariable Long id,
			@Valid @RequestBody VenueRequestDto request) {
		return ResponseEntity.ok(venueService.updateVenue(id, request));
	}
	
	@GetMapping("/city/{city}")
	public ResponseEntity<List<VenueResponseDto>> getVenuesByCity(
			@PathVariable String city) {
		return ResponseEntity.ok(venueService.getVenuesByCity(city));
	}
	
	@GetMapping("/ground-type/{type}")
	public ResponseEntity<List<VenueResponseDto>> getVenuesByGroundType(
			@PathVariable GroundType type) {
		return ResponseEntity.ok(
				venueService.getVenuesByGroundType(type));
	}
	
	@GetMapping("/search")
	public ResponseEntity<List<VenueResponseDto>> searchVenuesByName(
			@RequestParam String name) {
		return ResponseEntity.ok(venueService.searchVenuesByName(name));
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteVenue(@PathVariable Long id) {
		venueService.deleteVenue(id);
		return ResponseEntity.noContent().build();
	}
}

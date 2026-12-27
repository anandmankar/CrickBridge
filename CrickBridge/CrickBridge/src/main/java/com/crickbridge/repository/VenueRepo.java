package com.crickbridge.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.crickbridge.entities.GroundType;
import com.crickbridge.entities.Venue;

public interface VenueRepo extends JpaRepository<Venue, Long> {
	List<Venue> findByVenueCityIgnoreCase(String venueCity);
	
	List<Venue> findByVenueNameContainingIgnoreCase(String venueName);
	
	boolean existsByVenueNameIgnoreCaseAndVenueCityIgnoreCase(
			String venueName, String venueCity);
	
	List<Venue> findByGroundType(GroundType groundType);
	
}

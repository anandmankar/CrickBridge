package com.crickbridge.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.crickbridge.entities.Venue;

public interface VenueRepo extends JpaRepository<Venue, Long> {

}

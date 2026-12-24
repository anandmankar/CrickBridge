package com.crickbridge.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.crickbridge.entities.BallDelivery;

public interface BallDeliveryRepo extends JpaRepository<BallDelivery, Long> {

}

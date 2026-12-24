package com.crickbridge.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.crickbridge.entities.Player;

public interface PlayerRepo extends JpaRepository<Player, Long> {

}

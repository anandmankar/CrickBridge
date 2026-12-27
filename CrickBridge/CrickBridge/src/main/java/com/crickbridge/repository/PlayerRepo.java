package com.crickbridge.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import com.crickbridge.entities.Player;

public interface PlayerRepo extends JpaRepository<Player, Long>,
                                    JpaSpecificationExecutor<Player>{

}

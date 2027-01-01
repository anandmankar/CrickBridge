package com.crickbridge.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.crickbridge.entities.BattingStyle;
import com.crickbridge.entities.BowlingStyle;
import com.crickbridge.entities.Player;
import com.crickbridge.entities.PlayerRole;

public interface PlayerRepo extends JpaRepository<Player, Long>{

	    List<Player> findByPlayerRole(PlayerRole role);

	    List<Player> findByBattingStyle(BattingStyle style);

	    List<Player> findByBowlingStyle(BowlingStyle style);
	    
	    List<Player> findByUser_UserFirstNameContainingIgnoreCase(String name);

}

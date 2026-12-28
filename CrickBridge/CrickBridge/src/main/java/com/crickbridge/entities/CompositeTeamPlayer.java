package com.crickbridge.entities;

import java.io.Serializable;

import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@EqualsAndHashCode
@NoArgsConstructor
@AllArgsConstructor
//for getting the composite primary key , we need an extra class for the key; 
//which implements the Serializable interface and must overrides the .equals() and .hashCode()
//And where we using this as a primary key , there we need to add @IdClass(CompositeTeamPlayer.class)
public class CompositeTeamPlayer implements Serializable {
	
	private Long team;
	
	private Long player;
}

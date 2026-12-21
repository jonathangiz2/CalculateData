package com.jonaaagiz.lens.managers;


import java.util.ArrayList;
import entitys.Fighter;





class FighterManager {
	
	ArrayList<Fighter> Fighters = new ArrayList<Fighter>();
	
	
	public String addFighter(Fighter fighter) {
		Fighters.add(fighter);
		return "Agregado " + fighter.name;
	}
	
	
	
	
	
	
	
	
	
}

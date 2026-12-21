package com.jonaaagiz.lens.managers;


import java.util.ArrayList;
import entitys.ObjectFighter;
import android.util.JsonReader;





class FighterManager {
	
	
	
	
	ArrayList<ObjectFighter> Fighters = new ArrayList<ObjectFighter>();
	
	
	
	
	public String addFighter(ObjectFighter fighter) {
		
		
		
		
		
		Fighters.add(fighter);
		return "added to the list" + fighter.name;
	}
	
	
	
	
	
	
	
	
	
}

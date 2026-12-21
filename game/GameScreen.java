package game;


import java.util.ArrayList;
import entitys.ObjectFighter;
import java.util.Scanner;


public class GameScreen {
	
	// game manager, main loop
	static boolean running = true; 
	
	public Scanner input = new Scanner(System.in);
	
	
	
	
	// RESOURCE CREATION
	
	ArrayList<ObjectFighter> fighterList;
	
	public GameScreen() {
		
		
		
		
		
	}
	

	
	
	public void run() {
		
		
		
		
		
		
		render();
		
	}
	
	
	
	
	
	
	
	public void render() {
		while (GameScreen.running) {
			System.out.println("SUCCESSFULLY EXECUTED");
;			
			
			
			
			GameScreen.running = false;
		}
	}
	
	
	
	
}









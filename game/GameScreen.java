package game;


import java.util.ArrayList;
import entitys.Fighter;
import java.util.Scanner;
import enums.FighterType;


public class GameScreen {
	
	public Scanner input = new Scanner(System.in);
	
	static boolean running = true;
	
	ArrayList<Fighter> fighterList;
	
	public GameScreen() {
		
		
		
		
		
	}
	
	
	ArrayList<Fighter> brawlersList;
	
	
	public void run() {
		
		
		fighterList = new ArrayList<Fighter>();
		
		
		
		render();
		
	}
	
	
	
	
	
	
	
	public void render() {
		while (GameScreen.running) {
			
			
			
			
			
			GameScreen.running = false;
		}
	}
	
	
	
	
}









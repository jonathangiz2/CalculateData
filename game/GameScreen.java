package game;


import java.util.ArrayList;
import entitys.Brawlers;
import java.util.Scanner;
import enums.BrawlerType;


public class GameScreen {
	
	public Scanner input = new Scanner(System.in);
	
	static boolean running = true;
	
	
	Brawlers shelly;
	
	
	
	public GameScreen() {
		
		
		Brawlers Shelly = new Brawlers("Shelly", BrawlerType.DESTRUCTOR);
		
		
	}
	
	
	ArrayList<Brawlers> brawlersList;
	
	
	public void run() {
		
		brawlersList = new ArrayList<Brawlers>();
		
		
		
		render();
		
	}
	
	
	
	
	
	
	
	public void render() {
		while (GameScreen.running) {
			System.out.println(shelly.name);
			
			
			
			
			GameScreen.running = false;
		}
	}
	
	
	
	
}









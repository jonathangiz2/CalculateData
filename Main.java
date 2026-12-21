package com.jonaaagiz.lens;

import java.util.Scanner;
import entitys.ObjectFighter;
import game.GameScreen;
import enums.FighterType;



/*

-------- version 3 --------

*/

public class Main {
     
    
    static public void main(String[] args) {
        
        
        ObjectFighter figtherBandit = new ObjectFighter("BANDIT", FighterType.DAMAGE_DEALER);
        
       
        GameScreen app = new GameScreen();
        
        
       
        try {
            app.run();
        } catch (Exception NullPointerException) {
            System.out.println("Error starting the program, there is a NullPointerException");
        }
        
            
        
        
    }
}

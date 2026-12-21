package com.jonaaagiz.lens;

import java.util.Scanner;
import entitys.Fighter;
import game.GameScreen;



/*

-------- version 3 --------

*/

public class Main {
     
    
    static public void main(String[] args) {
       
       
        GameScreen app = new GameScreen();
        
        
       
        try {
            app.run();
        } catch (Exception NullPointerException) {
            System.out.println("Error starting the program, there is a NullPointerException");
        }
        
            
        
        
    }
}

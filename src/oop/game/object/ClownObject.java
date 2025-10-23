/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package oop.game.object;

import oop.game.world.StandardWorld;

/**
 *
 * @author PC
 */
public class ClownObject extends ImageObject{
    
    private static ClownObject clown;
    private StandardWorld world;
    
    private ClownObject(){
      super(675,377,"clown.png");
}

    public static ClownObject getClown(){
        if (clown==null) 
            clown = new ClownObject();
            return clown;
    }
    
       @Override
    public void setY(int y) {
        
    }
    
    
}

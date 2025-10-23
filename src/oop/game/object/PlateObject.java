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
public class PlateObject extends ImageObject{
        
        private StandardWorld world;

   
    public PlateObject(int x, int y, String imagePath, StandardWorld world) {
        super(x, y, imagePath);
        this.world = world;
    }


  @Override
    public void setY(int My){
        if (!isHorizontal()) {
           super.setY(My);
        }
        
    }
    
    
 @Override
 
    public void setX (int Mx ){
           ClownObject clown = (ClownObject) world.getControlableObjects().get(0);  

           if (world.isControlLeft(this)) {
               super.setX(clown.getX());
           }
           else if (world.isControlRight(this)) {
               super.setX(clown.getX() + 150);
           }
           else if (this.getX() == 800 || this.getX() == 150 ) {
               
           }
           else {
              super.setX(Mx); 
           }

    }
    
}

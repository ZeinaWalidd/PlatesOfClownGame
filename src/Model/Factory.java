/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import oop.game.object.BombObject;
import oop.game.object.HammerObject;
import oop.game.object.ImageObject;
import oop.game.object.PlateObject;
import oop.game.world.StandardWorld;

/**
 *
 * @author PC
 */
public class Factory {

    public static ImageObject createObject(int x, int y, String imagePath)
    { if (imagePath =="bomb.png")
       { BombObject bomb= new BombObject(x,y,imagePath);
         return bomb ;
         }
    else if (imagePath=="hammer.png")
    {
        HammerObject ham = new HammerObject(x,y,imagePath);
        return ham ;
    }
    else if (imagePath=="lives.png" || imagePath == "background.png")
    {
        ImageObject liv = new ImageObject(x,y,imagePath);
        return liv ;
    }
        return null;
    }
}

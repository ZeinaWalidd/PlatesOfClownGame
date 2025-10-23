/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package oop.game.object;

import eg.edu.alexu.csd.oop.game.GameObject;
import java.awt.image.BufferedImage;
import java.io.IOException;
import javax.imageio.ImageIO;
import oop.game.world.StandardWorld;



/**
 *
 * @author PC
 */
public class ImageObject implements GameObject{
    private static final int MAX_MSTATE = 1;
    private BufferedImage[] spriteImages;
    private int x;
    private int y;
    private boolean visible;
   private StandardWorld world;
    private String imagePath;
    private boolean horizontal=false;
    
   

    public ImageObject(int x, int y, String imagePath) {
        this.x = x;
        this.y = y;
        this.imagePath = imagePath;
        this.spriteImages = new BufferedImage[MAX_MSTATE];
        this.visible = true;

        try {
            spriteImages[0] = ImageIO.read(getClass().getClassLoader().getResourceAsStream(imagePath));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    

     public ImageObject(){
         
     }
    public String getPath(){
        return imagePath;
    }
            
    @Override
    public int getX() {
        return x;
    }
    

    @Override
    public void setX(int x) {
        this.x = x;
    }

    @Override
    public int getY() {
        return y;
    }

    @Override
    public void setY(int y) {
        this.y = y;
    }

    @Override
    public int getWidth() {
        return spriteImages[0].getWidth();
    }

    @Override
    public int getHeight() {
        return spriteImages[0].getHeight();
    }

    @Override
    public boolean isVisible() {
        return visible;
    }
    
    public void setVisible(boolean visible) {
        this.visible = visible;
    }
    


    @Override
    public BufferedImage[] getSpriteImages() {
        return spriteImages;
    }
    
       public void setHorizontal(boolean horizontal) {
        this.horizontal = horizontal;
    }

    public boolean isHorizontal() {
        return horizontal;
    }
    
}

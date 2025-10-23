/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package oop.game.world;

import Model.ContinueState;
import Model.EasyStrategy;
import Model.Factory;
import Model.GameOverState;
import Model.Strategy;
import eg.edu.alexu.csd.oop.game.GameObject;
import eg.edu.alexu.csd.oop.game.World;
import java.util.LinkedList;
import java.util.List;
import oop.game.object.BombObject;
import oop.game.object.ClownObject;
import oop.game.object.HammerObject;
import oop.game.object.ImageObject;
import oop.game.object.Iterator;
import oop.game.object.PlateNames;
import oop.game.object.PlateObject;



/**
 *
 * @author PC
 */
public class StandardWorld implements World{
    private static int MAX_TIME = 1 * 60 * 1000; // 1 minute


    private static int DEFAULT_SPEED = 10;
    private static int DEFAULT_CONTROL_SPEED = 20;
    private static int NUM_OF_MOVING_OBJ = 10;
    private long startTime;
    private int score;

    private final int width;
    private final int height;
   private Strategy gameStrategy;
    private final List<GameObject> constant;
    private final List<GameObject> moving;
    private final List<GameObject> control;
    private  List<GameObject> controlLeft;
        private  List<GameObject> controlRight;
    
     public StandardWorld(int width, int height  , Strategy gameStrategy ) {
        this.gameStrategy = gameStrategy;
        this.width = width;
        this.height = height;

        this.startTime = System.currentTimeMillis();
        this.score = 0;

        this.constant = new LinkedList<>();
        this.moving = new LinkedList<>();
        this.control = new LinkedList<>();
        this.controlLeft = new LinkedList<>();
        this.controlRight = new LinkedList<>();
        createGameObject();
    }
     
         private void createGameObject() {
             
               //Add backgroud
       constant.add(Factory.createObject(0, 0, "background.png"));
       if (gameStrategy instanceof EasyStrategy){
       constant.add( Factory.createObject(0, 0, "lives.png"));
       constant.add( Factory.createObject(60, 0, "lives.png"));
       constant.add(Factory.createObject(120, 0, "lives.png"));
       constant.add(Factory.createObject(180, 0, "lives.png"));
       constant.add(Factory.createObject(240, 0, "lives.png"));
       }
       else {
       constant.add( Factory.createObject(0, 0, "lives.png"));
       constant.add( Factory.createObject(60, 0, "lives.png"));
       constant.add(Factory.createObject(120, 0, "lives.png"));
       }
      
    
       
       

        //Add moving Objects
        for (int i = 0; i < NUM_OF_MOVING_OBJ; i++) {
          
            PlateNames plateNames = new PlateNames();
            for (Iterator iter = plateNames.getIterator() ; iter.hasNext();) {
                String imagePath = (String) iter.next();
                PlateObject plate = new PlateObject((int) (Math.random() * width), (int) (Math.random() * height  /2), imagePath, this);
                plate.setHorizontal(false);
            moving.add(plate);
            
            
            }          
        }
        
       
        for (int i=0; i< getBombs();i++){
            BombObject bomb = (BombObject) Factory.createObject((int) (Math.random() * width), (int) (Math.random() * height  /2) , "bomb.png");
            moving.add(bomb);

        }
        
        for (int i=0; i< getHammers() ; i++){
            HammerObject hammer = (HammerObject) Factory.createObject((int) (Math.random() * width), (int) (Math.random() * height  /2) , "hammer.png");
            moving.add(hammer);
        }

        //Add control objects
        ClownObject clownObject = ClownObject.getClown();
        control.add(clownObject);
 
        

    }

    public List<GameObject> getControlLeft() {
        return controlLeft;
    }
    
     public List<GameObject> getControlRight() {
        return controlRight;
    }
         

    @Override
    public List<GameObject> getConstantObjects() {
        return constant;
    }

    @Override
    public List<GameObject> getMovableObjects() {
        return moving;
    }

    @Override
    public List<GameObject> getControlableObjects() {
        return control;
    }

    @Override
    public int getWidth() {
        return width;
    }

    @Override
    public int getHeight() {
        return height;
    }
    
    private boolean intersect(GameObject o1, GameObject o2) {
        return (Math.abs((o1.getX() + o1.getWidth() / 2) - (o2.getX() + o2.getWidth() / 2)) <= o1.getWidth())
                && (Math.abs((o1.getY() + o1.getHeight() / 2) - (o2.getY() + o2.getHeight() / 2)) <= o1.getHeight());
    }

    @Override
    public boolean refresh() {
      boolean timeout = System.currentTimeMillis() - startTime > MAX_TIME; // time end and game over
       for (int i = 0; i < moving.size(); i++) {
           if (constant.size() == 1 ) {
               GameOverState gameover = new GameOverState();
               return gameover.changeState();                //no lives left
           }
           else if (moving.get(i) instanceof PlateObject){
               PlateObject plate = (PlateObject) moving.get(i);
           moveDown(plate);
           checkLeft(plate);
           checkRight(plate);
           UpdateScoreL();
           UpdateScoreR();
       }
           else if (moving.get(i) instanceof BombObject) {
               BombObject bomb = (BombObject) moving.get(i);
               moveDown(bomb);
               checkLeft(bomb);
               checkRight(bomb);
               
               
           }
           else if (moving.get(i) instanceof HammerObject){
               HammerObject hammer = (HammerObject) moving.get(i);
               moveDown(hammer);
               checkLeft(hammer);
               checkRight(hammer);
                       
           }
           
       }
        if (timeout)
        {         GameOverState gameover = new GameOverState();
            return gameover.changeState(); }
        else {
            ContinueState cont = new ContinueState();
            return cont.changeState();
        }
    }
    
    public void moveDown(ImageObject o){
        o.setY(o.getY() + 1); 
        if (o.getY() + 100 >= height) {         //reuse plates in other positions
                o.setY(-1 * (int) (Math.random() * getHeight()));
                o.setX((int) (Math.random() * getWidth()));         
            }
    }
    
  public boolean intersectLeft(GameObject o){
               ClownObject clown = (ClownObject) control.get(0);
               return (Math.abs(clown.getX() - o.getX()) <= o.getWidth() - 10 && o.getY() == control.get(0).getY() - 10);
              
        }
  
  public boolean intersectRight(GameObject o){
      ClownObject clown = (ClownObject) control.get(0);
      return (Math.abs(clown.getX() + 200 - o.getX()) <= o.getWidth() - 10 && o.getY() == control.get(0).getY() - 10);
  }
           
  
  public void UpdateScoreL(){
      if (controlLeft.size()>= 3){ 
          
          PlateObject p1 = (PlateObject) controlLeft.get(controlLeft.size() -1);
          PlateObject p2 = (PlateObject) controlLeft.get(controlLeft.size() -2);
          PlateObject p3 = (PlateObject) controlLeft.get(controlLeft.size() -3);
          if (p1.getPath().equals(p2.getPath()) && p2.getPath().equals(p3.getPath())) {
              
                controlLeft.remove(controlLeft.size() - 1);
                controlLeft.remove(controlLeft.size() - 1);
                controlLeft.remove(controlLeft.size() - 1);
                control.remove(p1);
                control.remove(p2);
                control.remove(p3);
                score+=10;
          }

      }
  }
  
  public void UpdateScoreR(){
      if (controlRight.size()>= 3){
          PlateObject p1 = (PlateObject) controlRight.get(controlRight.size() -1);
          PlateObject p2 = (PlateObject) controlRight.get(controlRight.size() -2);
          PlateObject p3 = (PlateObject) controlRight.get(controlRight.size() -3);
          if (p1.getPath().equals(p2.getPath()) && p2.getPath().equals(p3.getPath())) {

              controlRight.remove(controlRight.size() - 1);
                controlRight.remove(controlRight.size() - 1);
                controlRight.remove(controlRight.size() - 1);
                control.remove(p1);
                control.remove(p2);
                control.remove(p3);
                score+=10;
              
              
              
          }

      }
  }
  
  public void checkLeft(GameObject o){
             ClownObject clown = (ClownObject) control.get(0);
             boolean flg=false;
             if (o instanceof PlateObject){
                 flg=true;
             }
      if (controlLeft.isEmpty() ){
           if (o.isVisible() && intersectLeft(o) && flg ){
               o.setY(clown.getY() - o.getHeight() + 47);
               o.setX(clown.getX());
               ((ImageObject)o).setHorizontal(true);
               control.add(o);
               controlLeft.add(o);
               moving.remove(o);

           }
         else if (flg == false && intersectLeft(o) && o.isVisible() && o instanceof BombObject) {
               
                moving.remove(o);
                if (constant.size() > 1)
               constant.remove(constant.size() - 1);
           }
         else if(flg == false && intersectLeft(o) && o.isVisible() && o instanceof HammerObject) 
         {
             moving.remove(o);   
         }
           }
 
           else if (o.isVisible() && intersect(o, controlLeft.get(controlLeft.size() - 1))){
               if (flg){
                   
               o.setY(controlLeft.get(controlLeft.size() - 1).getY() - o.getHeight() + 10);
               o.setX(clown.getX());
               ((ImageObject)o).setHorizontal(true);
               control.add(o);
               controlLeft.add(o);
               moving.remove(o);
               }
              else if ( !flg && o instanceof BombObject )  {
                  moving.remove(o);
                  if (constant.size() > 1)
               constant.remove(constant.size() - 1);
                                                        
               }
              else if (!flg && o instanceof HammerObject) {
                   PlateObject h1 = (PlateObject) controlLeft.get(controlLeft.size() -1);
          
              if (controlLeft.size() == 1) {
                 moving.remove(o);
                 controlLeft.remove(controlLeft.size() - 1);
                 control.remove(h1);
             }
             else {
              PlateObject h2 = (PlateObject) controlLeft.get(controlLeft.size() - 2);

                 moving.remove(o);
                 controlLeft.remove(controlLeft.size() - 1);
                 controlLeft.remove(controlLeft.size() - 1);
                 control.remove(h1);
                 control.remove(h2);

             }
              }
           
           }

           
           
        
  }
    
  
    public void checkRight(GameObject o){
            ClownObject clown = (ClownObject) control.get(0);
            boolean flg=false;
             if (o instanceof PlateObject){
                 flg=true;
             }
      if (controlRight.isEmpty()){
           if (o.isVisible() && intersectRight(o) && flg){
               o.setY(clown.getY() - o.getHeight() + 47);
               o.setX(clown.getX() + 150);
               ((ImageObject)o).setHorizontal(true);
               control.add(o);
               controlRight.add(o);
               moving.remove(o);
           }
           else if (flg == false && intersectRight(o) && o.isVisible() && o instanceof BombObject) {
               
                moving.remove(o);
                if (constant.size() > 1)
               constant.remove(constant.size() - 1);
           }
           else if ( !flg && intersectRight(o) && o.isVisible() && o instanceof HammerObject) {
               moving.remove(o);
           }
           }
           else if (o.isVisible() && intersect(o, controlRight.get(controlRight.size() - 1))){
               if (flg){
               o.setY(controlRight.get(controlRight.size() - 1).getY() - o.getHeight() + 10);
               o.setX(clown.getX() + 150);
               ((ImageObject)o).setHorizontal(true);
               control.add(o);
               controlRight.add(o);
               moving.remove(o);
               }
               else if ( !flg && o instanceof BombObject )  {
                  moving.remove(o);
                  if (constant.size() > 1)
               constant.remove(constant.size() - 1);
                                                        
               }
               else if (!flg && o instanceof HammerObject) {
                   PlateObject h1 = (PlateObject) controlRight.get(controlRight.size() -1);
          
              if (controlRight.size() == 1) {
                 moving.remove(o);
                 controlRight.remove(controlRight.size() - 1);
                 control.remove(h1);
             }
             else {
              PlateObject h2 = (PlateObject) controlRight.get(controlRight.size() - 2);

                 moving.remove(o);
                 controlRight.remove(controlRight.size() - 1);
                 controlRight.remove(controlRight.size() - 1);
                 control.remove(h1);
                 control.remove(h2);

              
               }
           }
    }
    }  
      public boolean isControlRight(GameObject o){
         for (int i=0; i<= controlRight.size() - 1; i++){
             if (controlRight.get(i) == o) {
                 return true;
             }
         }
         return false;
      }
      
       public boolean isControlLeft(GameObject o){
         for (int i=0; i<= controlLeft.size() - 1; i++){
             if (controlLeft.get(i) == o) {
                 return true;
             }
         }
         return false;
      }
    
    
    @Override
    public String getStatus() {
        return "Score= " + score + "   |   Time= " + Math.max(0, (MAX_TIME - (System.currentTimeMillis() - startTime)) / 1000);
    }

    @Override
    public int getSpeed() {
        return DEFAULT_SPEED;
    }

    @Override
    public int getControlSpeed() {
        return DEFAULT_CONTROL_SPEED;
    }

    public  int getBombs() {
        return gameStrategy.getBombs();
    }
    
    public int getHammers(){
        return gameStrategy.getHammers();
    }
    
    
    
}

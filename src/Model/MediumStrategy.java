/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author PC
 */
public class MediumStrategy implements Strategy{

 

    @Override
    public int getBombs() {
        return 8;
    }
    
    @Override
    public int getHammers(){
        return 10;
    }
    
}

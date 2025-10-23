/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author PC
 */
public class EasyStrategy implements Strategy{



    @Override
    public int getBombs() {
        return 5;
    }
    
    @Override
    public int getHammers(){
        return 0;
    }
    
}

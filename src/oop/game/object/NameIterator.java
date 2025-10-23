/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package oop.game.object;

/**
 *
 * @author PC
 */
public class NameIterator implements Iterator{
        private int i;
        private PlateNames plateNames = new PlateNames();
    @Override
    public boolean hasNext() {
         if(i < plateNames.getNames().length){
            return true;
         }
         return false;
    }

    @Override
    public Object next() {
        if(this.hasNext()){
            return plateNames.getNames()[i++];
         }
         return null;
    }
    
}

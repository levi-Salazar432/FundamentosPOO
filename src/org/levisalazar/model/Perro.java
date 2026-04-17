
package org.levisalazar.model;

/**
 *
 * @author informatica
 */
public class Perro extends Animal {
    private boolean entrenado;
    
    public void traerPelota(){
        System.out.println("El perro " + super.getNombre() + " Trae la pelota ");
        
    }
    
    //get y set 
    
    public boolean getEntrenado(){
        retur this.entrenado; 
    }
    public void SetEntrenado(boolean entrenado){
        this.entrenado = entrenado; 
        
    }
    
}

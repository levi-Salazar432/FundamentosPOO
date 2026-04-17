
package org.levisalazar.system;

import org.levisalazar.model.Perro;
/**
 *
 * @author informatica
 */
public class Principal {
    //main 
    public static void main(String[] args) {
        //sout
        System.out.println("Hola Mundo estoy en Kinal");
        Perro perro1 = new Perro();
        perro1.setNombre("Chuleta");
        System.out.println("El nombre del perro: " + perro1.getNombre());
        
        perro1.traerPelota(); 
    }
    
}
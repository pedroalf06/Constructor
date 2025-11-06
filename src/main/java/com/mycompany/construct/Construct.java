/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.construct;

/**
 *
 * @author Usuario
 */
public class Construct {
    
    private String nombre;
    private int edad;
    
    public Construct(String nombre, int edad){
        this.nombre = nombre;
        this.edad = edad;
    }

    public static void main(String[] args) {
        Construct c= new Construct("Pedro",15) ;
        
        System.out.println("datos: " + c.nombre);
        System.out.println("datos: " + c.edad);
        
        
    }
}

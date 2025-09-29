/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Animalese;

/**
 *
 * @author Owen_04
 */
public abstract class Animal {
    protected String nombre;
    protected int edad;

    public Animal(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    public abstract void hacerSonido();
    public abstract void moverse();

    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }
    public interface Mascota {
    void jugar();
}
}

    
    


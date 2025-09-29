/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Animalese;

/**
 *
 * @author Owen_04
 */
public class Pajaro extends Animal {
        public Pajaro(String nombre, int edad) {
        super(nombre, edad);
    }

    @Override
    public void hacerSonido() {
        System.out.println("Soy un Pájaro llamado \"" + getNombre() + "\", tengo " + getEdad() + " años.");
        System.out.println("Pío pío!");
    }

    @Override
    public void moverse() {
        System.out.println("Estoy volando.");
    }
}


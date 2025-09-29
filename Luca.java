/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package Animalese;

import Animalese.Animal.Mascota;


/**
 *
 * @author Owen_04
 */
public class Luca {

    public static void main(String[] args) {
        Animal[] zoo = new Animal[1];
        zoo[0] = new Pajaro("Piolín", 2);

        for (Animal animal : zoo) {
            animal.hacerSonido();
            animal.moverse();

            if (animal instanceof Mascota) {
                ((Mascota) animal).jugar();
            }

            System.out.println(); // separación
        }
    }
}

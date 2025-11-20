/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kata4.animales;

/**
 *
 * @author leanf
 */
public class Perro extends Animal {
    
    public Perro(String nombre) {
        super(nombre); // Llama al constructor de Animal
    }

    @Override
    public void hacerSonido() {
        System.out.println("¡Guau Guau!");
    }
}
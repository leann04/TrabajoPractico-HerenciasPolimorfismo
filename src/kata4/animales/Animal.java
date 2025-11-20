/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kata4.animales;

/**
 *
 * @author leanf
 */
public class Animal {
    protected String nombre;

    public Animal(String nombre) {
        this.nombre = nombre;
    }

    // Método que se hereda sin cambios (reutilización de código)
    public void describirAnimal() {
        System.out.print("Soy un animal llamado " + nombre + " y hago: ");
    }

    // Método genérico diseñado para ser sobrescrito
    public void hacerSonido() {
        System.out.println("... (sonido desconocido)");
    }
}
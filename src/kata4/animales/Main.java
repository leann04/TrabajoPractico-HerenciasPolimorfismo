/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kata4.animales;

/**
 *
 * @author leanf
 */
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // 1. Crear lista polimórfica (referencia de la superclase)
        List<Animal> granja = new ArrayList<>();

        // 2. Agregar instancias de diferentes subclases
        granja.add(new Perro("Firulais"));
        granja.add(new Gato("Garfield"));
        granja.add(new Vaca("Lola"));
        granja.add(new Animal("Bicho Raro")); // Instancia base para ver la diferencia

        // 3. Recorrer la lista invocando el comportamiento
        System.out.println("--- Sonidos de la Granja ---");
        for (Animal a : granja) {
            // describirAnimal() es igual para todos (herencia)
            a.describirAnimal();
            
            // hacerSonido() cambia según el objeto real (polimorfismo)
            a.hacerSonido();
        }
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kata1.vehiculos;

/**
 *
 * @author leanf
 */
public class Main {
    public static void main(String[] args) {
        // 1. Instanciar un auto pasando todos los datos (marca, modelo, puertas)
        Auto miAuto = new Auto("Toyota", "Corolla", 4);

        // 2. Mostrar su información completa
        // Esto llamará al método sobrescrito en la clase Auto
        System.out.println("--- Resultado de la Kata 1 ---");
        miAuto.mostrarInfo();
    }
}

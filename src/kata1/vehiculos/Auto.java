/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kata1.vehiculos;

/**
 *
 * @author leanf
 */
public class Auto extends Vehiculo {
    private int cantidadPuertas;

    // Constructor que usa super() para inicializar la parte del padre
    public Auto(String marca, String modelo, int cantidadPuertas) {
        super(marca, modelo); // Llama al constructor de Vehiculo
        this.cantidadPuertas = cantidadPuertas;
    }

    // Sobrescritura del método (@Override)
    @Override
    public void mostrarInfo() {
        super.mostrarInfo(); // Reutiliza el código de la clase Vehiculo
        // Agrega la información específica del Auto
        System.out.println(" | Puertas: " + cantidadPuertas);
    }
}

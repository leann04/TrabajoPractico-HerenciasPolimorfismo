/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kata1.vehiculos;

/**
 *
 * @author leanf
 */
public class Vehiculo {
    // Atributos protegidos para que las subclases puedan acceder si fuera necesario,
    // aunque lo ideal es usar getters.
    protected String marca;
    protected String modelo;

    // Constructor para inicializar los atributos básicos
    public Vehiculo(String marca, String modelo) {
        this.marca = marca;
        this.modelo = modelo;
    }

    // Método base para mostrar información
    public void mostrarInfo() {
        System.out.print("Vehículo: " + marca + " " + modelo);
    }
}


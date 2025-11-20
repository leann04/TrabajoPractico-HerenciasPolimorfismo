/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kata3.empleados;

/**
 *
 * @author leanf
 */
public abstract class Empleado {
    protected String nombre;

    public Empleado(String nombre) {
        this.nombre = nombre;
    }

    // Método abstracto: Obliga a las subclases a definir cómo se calcula el sueldo.
    // No tiene cuerpo (llaves), termina en punto y coma.
    public abstract double calcularSueldo();

    public String getNombre() {
        return nombre;
    }
}

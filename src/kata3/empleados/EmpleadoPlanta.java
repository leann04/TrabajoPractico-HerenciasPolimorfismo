/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kata3.empleados;

/**
 *
 * @author leanf
 */
public class EmpleadoPlanta extends Empleado {
    private double sueldoBasico;
    private double bono;

    public EmpleadoPlanta(String nombre, double sueldoBasico, double bono) {
        super(nombre);
        this.sueldoBasico = sueldoBasico;
        this.bono = bono;
    }

    @Override
    public double calcularSueldo() {
        return sueldoBasico + bono;
    }

    // Método específico de esta clase (para probar el downcasting)
    public void renovarBeneficios() {
        System.out.println(" -> Beneficios de planta renovados para " + nombre);
    }
}

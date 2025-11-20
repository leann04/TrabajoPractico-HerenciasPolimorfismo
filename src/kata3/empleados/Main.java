/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kata3.empleados;

/**
 *
 * @author leanf
 */
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        // 1. Crear lista heterogénea (Polimorfismo)
        ArrayList<Empleado> personal = new ArrayList<>();

        // 2. Agregar diferentes tipos de empleados
        personal.add(new EmpleadoPlanta("Carlos", 800000, 100000));
        personal.add(new EmpleadoTemporal("Ana", 40, 5000)); // 40 horas a $5000 c/u
        personal.add(new EmpleadoTemporal("Marcos", 20, 5000));

        // 3. Recorrer la lista
        System.out.println("--- Reporte de Sueldos ---");
        for (Empleado emp : personal) {
            
            // Llamada Polimórfica: Se ejecuta el método de la subclase correspondiente
            System.out.println("Empleado: " + emp.getNombre() + " | Sueldo: $" + emp.calcularSueldo());

            // 4. Uso de instanceof y Downcasting
            if (emp instanceof EmpleadoPlanta) {
                // Si es de planta, lo convertimos (downcasting) para usar sus métodos exclusivos
                EmpleadoPlanta planta = (EmpleadoPlanta) emp;
                planta.renovarBeneficios();
            } else if (emp instanceof EmpleadoTemporal) {
                System.out.println(" -> Es personal contratado por horas.");
            }
        }
    }
}

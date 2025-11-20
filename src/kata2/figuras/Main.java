/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kata2.figuras;

/**
 *
 * @author leanf
 */
public class Main {
    public static void main(String[] args) {
        // Array polimórfico: El tipo es Figura, pero los objetos son hijos
        Figura[] figuras = {
            new Circulo("Círculo Rojo", 5.0),
            new Rectangulo("Rectángulo Azul", 4.0, 6.0)
        };

        for (Figura f : figuras) {
            System.out.println("Área de " + f.nombre + ": " + String.format("%.2f", f.calcularArea()));
        }
    }
}
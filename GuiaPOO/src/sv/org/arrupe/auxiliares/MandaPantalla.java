/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sv.org.arrupe.auxiliares;
import sv.org.arrupe.escritura.*;

/**
 *
 * @author dell
 */
public class MandaPantalla {
    public static void main(String[] args) {
    Pantalla primera = new Pantalla();

    primera.conSalto("Esto es un renglón con salto de línea");
    primera.conSalto("Esta línea también tiene salto");
    primera.sinSalto("Linea Continua");
    primera.sinSalto("Linea Continua");
    primera.conSalto("Esta linea si tiene salto!");
    primera.sinSalto("Termina sin salto");

    System.out.println("Se termina el uso de funciones");
}
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package guiapoo;

/**
 *
 * @author dell
 */
import javax.swing.JOptionPane;

public class PruebaTiempo1 {

    public static void main(String[] args) {

        Tiempo1 tiempo = new Tiempo1();

        String salida = "Hora universal inicial es: " +
                tiempo.aStringUniversal() +
                "\nHora estándar inicial es: " +
                tiempo.aStringEstandar();

        tiempo.establecerHora(13, 27, 6);

        salida += "\n\nHora universal después de establecerHora es: " +
                tiempo.aStringUniversal() +
                "\nHora estándar después de establecerHora es: " +
                tiempo.aStringEstandar();

        tiempo.establecerHora(99, 99, 99);

        salida += "\n\nDespués de intentar ajustes inválidos: " +
                "\nHora universal: " + tiempo.aStringUniversal() +
                "\nHora estándar: " + tiempo.aStringEstandar();

        JOptionPane.showMessageDialog(null, salida,
                "Prueba de la clase Tiempo1", JOptionPane.INFORMATION_MESSAGE);

        System.exit(0);
    }
}

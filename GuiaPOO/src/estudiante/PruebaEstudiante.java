/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package estudiante;
import javax.swing.JOptionPane;

public class PruebaEstudiante {
    public static void main(String[] args) {
        String nombre = JOptionPane.showInputDialog("Ingresa el nombre");
        String apellido = JOptionPane.showInputDialog("Ingresa el apellido");
        int edad = Integer.parseInt(JOptionPane.showInputDialog("Ingresa su edad"));

        Estudiante estu = new Estudiante(nombre, apellido, edad);
        estu.IngresoMaterias();
        estu.MostrarDatos();
    }
}

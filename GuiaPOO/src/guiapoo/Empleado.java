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

public class Empleado {
    private String nombre;
    private String apellido;

    public void mostrardatos() {
        JOptionPane.showMessageDialog(null, nombre + " " + apellido);
    }

    public void ingresodatos() {
        nombre = JOptionPane.showInputDialog("Ingrese el Nombre");
        apellido = JOptionPane.showInputDialog("Ingrese el Apellido");
    }
}

class Profesor extends Empleado {
    int sueldo;

    public void mostrar2() {
        mostrardatos();
        JOptionPane.showMessageDialog(null, sueldo);
    }

    public void ingreso2() {
        ingresodatos();
        String s = JOptionPane.showInputDialog("Ingrese el sueldo");
        sueldo = Integer.parseInt(s);
    }
}

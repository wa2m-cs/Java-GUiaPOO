/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package guiapoo;
import javax.swing.JOptionPane;


public class Persona {
    private String nombre;
    private String apellido;
    private String edad;
    
public Persona(){
    nombre="Daniel";
    apellido="Sosa";
    edad="31";
}

public Persona(String nombre,String apellido, String edad){
    this.nombre = nombre;
    this.apellido = apellido;
    this.edad = edad;
}
public void IngresoDatos(){
    nombre=JOptionPane.showInputDialog("Ingresa el nombre");
    apellido=JOptionPane.showInputDialog("Ingresa el apellido");
    edad=JOptionPane.showInputDialog("Ingresa su edad");
}
public void MostrarDatos(){
    System.out.println("Su nombre es: "+nombre);
    System.out.println("Su apellido es: "+apellido);
    System.out.println("Su edad es: "+edad);
    System.out.println("**********************************");
}
 public static void main(String[] args) {
        // TODO code application logic here
        Persona obj1 = new Persona();
        Persona obj2 = new Persona("Jaime","Castillo","25");
        
        obj1.MostrarDatos();
        obj1.IngresoDatos();
        obj1.MostrarDatos();
        
        obj2.MostrarDatos();
        obj1.apellido="Valle";
        obj1.MostrarDatos();
    }
}

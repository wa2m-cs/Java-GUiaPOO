/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package estudiante;
import javax.swing.JOptionPane;
/**
 *
 * @author dell
 */
public class Estudiante {
    private String nombre;
    private String apellido;
    private int edad;
    
    private String materia1,materia2, materia3,materia4,materia5; 
    
    
    public Estudiante(String nombre,String apellido, int edad){
    this.nombre = nombre;
    this.apellido = apellido;
    this.edad = edad;
}
    public void IngresoMaterias(){
      materia1=JOptionPane.showInputDialog("Ingrese la materia 1");
      materia2=JOptionPane.showInputDialog("Ingrese la materia 2");
      materia3=JOptionPane.showInputDialog("Ingrese la materia 3");
      materia4=JOptionPane.showInputDialog("Ingrese la materia 4");
      materia5=JOptionPane.showInputDialog("Ingrese la materia 5");
    }
   public void MostrarDatos(){
    System.out.println("Nombre del estudiante: "+nombre);
    System.out.println("Apellido del estudiante: "+apellido);
    System.out.println("Edad: "+edad);
    System.out.println("**********************************");
    System.out.println("Materia 1: "+materia1);
    System.out.println("Materia 2: "+materia2);
    System.out.println("Materia 3: "+materia3);
    System.out.println("Materia 4: "+materia4);
    System.out.println("Materia 5: "+materia5);
}
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sv.org.arrupe.notas;

/**
 *
 * @author dell
 */
public class Principal {
    public static void main(String[] args){
        Estudiante estudiante = new Estudiante("William","Mejía");
        estudiante.setNota1(8);
        estudiante.setNota2(15);
        estudiante.setNota3(10);
        System.out.println("Nota 1: "+ estudiante.getNota1());
        System.out.println("Nota 2: "+ estudiante.getNota2());
        System.out.println("Nota 3: "+ estudiante.getNota3());
        
    }
}

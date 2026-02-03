/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Calculadora;
import javax.swing.JOptionPane;
import CalculadoraBase.CalculadoraBasica;
import CalculadoraAvan.CalculadoraAvanzada;

public class PruebaCalcu {
    public static void main(String[] args) {
        CalculadoraBasica b = new CalculadoraBasica(1,2);
        CalculadoraAvanzada a = new CalculadoraAvanzada(3,4);
        
        System.out.println("Calculadora básica");
        System.out.println("suma: "+b.Suma());
        System.out.println("resta: "+b.resta());
        System.out.println("división: "+b.multiplicacion());
        System.out.println("multiplicación: "+b.division());
        System.out.println("***********************************");
        System.out.println("Calculadora avanzada");
        System.out.println("potencia: "+a.potencia());
        System.out.println("opuesto 1: "+a.opuesto1());
        System.out.println("opuesto 2: "+a.opuesto2());
        System.out.println("factorial del primer numero: "+a.factorial1());
        System.out.println("factorial del segundo numero: "+a.factorial2()); 
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CalculadoraBase;

/**
 *
 * @author dell
 */
public class CalculadoraBasica {
    private float num1;
    private float num2;
    public CalculadoraBasica(float num1, float num2){
            this.num1 = num1;
            this.num2 = num2;
    }
    public float Suma(){
        return num1 + num2;
}
    public float resta(){
        return num1 - num2;
}
    public float multiplicacion(){
        return num1 * num2;
}
    public float division(){
        if (num2 == 0) {
            throw new IllegalArgumentException("No se puede dividir entre 0");
        }
        return num1 / num2;
            
        
}
    
    
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package guiapoo;

/**
 *
 * @author dell
 */
public class Arboles {
    public Arboles(){
        System.out.println("Un árbol genérico");
    }
    public Arboles(String tipo) {
        System.out.println("Un árbol de tipo " + tipo);
    }

    public Arboles(int altura) {
        System.out.println("Un árbol de aprox.: " + altura + " metros");
    }

    public Arboles(int altura, String tipo) {
        System.out.println("Un " + tipo + " de " + altura + " metros");
    }

    public static void main(String[] args) {
        Arboles arbol1 = new Arboles(4);
        Arboles arbol2 = new Arboles("Pino");
        Arboles arbol3 = new Arboles();
        Arboles arbol4 = new Arboles(5, "Arce");
    }
}


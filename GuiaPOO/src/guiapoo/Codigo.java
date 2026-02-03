/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package guiapoo;

class Clase{
    static int contador;
    Clase(){
        contador++;
    }
    
    int getContador(){
return contador;
}
}

public class Codigo {
    public static void main(String[] args){
        Clase uno = new Clase();
        Clase dos = new Clase();
        Clase tres = new Clase();
        Clase cuatro = new Clase();
        System.out.println("Hemos declarado "+dos.getContador()+ " objetos");
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Animales;

import javax.swing.JOptionPane;

public class Animal {
    private String nombre;
    private int edad;
    private String alimento;

    public Animal(String nombre, int edad, String alimento) {
        this.nombre = nombre;
        this.edad = edad;
        this.alimento = alimento;
    }

    public String getNombre() { 
        return nombre; 
    }
    public int getEdad() { 
        return edad; 
    }
    public String getAlimento() {
        return alimento; 
    }

    public void mostrarDatos() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Alimento: " + alimento);
    }

    public static void main(String[] args) {
        Gallo gallo = new Gallo(
                JOptionPane.showInputDialog("Nombre del gallo:"),
                Integer.parseInt(JOptionPane.showInputDialog("Edad del gallo:")),
                JOptionPane.showInputDialog("Alimento del gallo:"),
                JOptionPane.showInputDialog("Color de plumas del gallo:")
        );

        Perro perro = new Perro(
                JOptionPane.showInputDialog("Nombre del perro:"),
                Integer.parseInt(JOptionPane.showInputDialog("Edad del perro:")),
                JOptionPane.showInputDialog("Alimento del perro:"),
                JOptionPane.showInputDialog("Color de pelaje del perro:")
        );

        Gato gato = new Gato(
                JOptionPane.showInputDialog("Nombre del gato:"),
                Integer.parseInt(JOptionPane.showInputDialog("Edad del gato:")),
                JOptionPane.showInputDialog("Alimento del gato:"),
                JOptionPane.showInputDialog("Color de ojos del gato:")
        );

        Hamster hamster = new Hamster(
                JOptionPane.showInputDialog("Nombre del hámster:"),
                Integer.parseInt(JOptionPane.showInputDialog("Edad del hámster:")),
                JOptionPane.showInputDialog("Alimento del hámster:"),
                Integer.parseInt(JOptionPane.showInputDialog("Cantidad de pulgas del hámster:"))
        );

        System.out.println("=== GALLO ===");
        gallo.mostrarDatos();

        System.out.println("\n=== PERRO ===");
        perro.mostrarDatos();

        System.out.println("\n=== GATO ===");
        gato.mostrarDatos();

        System.out.println("\n=== HÁMSTER ===");
        hamster.mostrarDatos();
    }
}

class Gallo extends Animal {
    private String colorPlumas;

    public Gallo(String nombre, int edad, String alimento, String colorPlumas) {
        super(nombre, edad, alimento);
        this.colorPlumas = colorPlumas;
    }

    @Override
    public void mostrarDatos() {
        super.mostrarDatos();
        System.out.println("Color de plumas: " + colorPlumas);
    }
}

class Perro extends Animal {
    private String colorPelaje;

    public Perro(String nombre, int edad, String alimento, String colorPelaje) {
        super(nombre, edad, alimento);
        this.colorPelaje = colorPelaje;
    }

    @Override
    public void mostrarDatos() {
        super.mostrarDatos();
        System.out.println("Color de pelaje: " + colorPelaje);
    }
}

class Gato extends Animal {
    private String colorOjos;

    public Gato(String nombre, int edad, String alimento, String colorOjos) {
        super(nombre, edad, alimento);
        this.colorOjos = colorOjos;
    }

    @Override
    public void mostrarDatos() {
        super.mostrarDatos();
        System.out.println("Color de ojos: " + colorOjos);
    }
}

class Hamster extends Animal {
    private int cantidadPulgas;

    public Hamster(String nombre, int edad, String alimento, int cantidadPulgas) {
        super(nombre, edad, alimento);
        this.cantidadPulgas = cantidadPulgas;
    }

    @Override
    public void mostrarDatos() {
        super.mostrarDatos();
        System.out.println("Cantidad de pulgas: " + cantidadPulgas);
    }
}

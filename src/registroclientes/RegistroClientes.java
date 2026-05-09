/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package registroclientes;

import java.util.Scanner;

/**
 *
 * @author yesse
 */
public class RegistroClientes {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner leer = new Scanner(System.in);

        String nombre;
        String dni;
        int edad;
        
        System.out.print("Ingrese nombre: ");
        nombre = leer.nextLine();

        System.out.print("Ingrese DNI: ");
        dni = leer.nextLine();

        System.out.print("Ingrese edad: ");
        edad = leer.nextInt();
        if (edad >= 18) {
        System.out.println("Cliente mayor de edad");
        } else {
         System.out.println("Cliente menor de edad");
        }

        System.out.println("DATOS REGISTRADOS");
        System.out.println("Nombre: " + nombre);
        System.out.println("DNI: " + dni);
        System.out.println("Edad: " + edad);
    
    }
    
}

package com.mycompany.estructuras;

import java.util.Scanner;

public class ESTRUCTURAS {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        String nombre, carrera;
        int edad;
        double estatura;

        System.out.print("Ingrese su nombre: ");
        nombre = entrada.nextLine();

        System.out.print("Ingrese su edad: ");
        edad = entrada.nextInt();
        entrada.nextLine();

        System.out.print("Ingrese su carrera: ");
        carrera = entrada.nextLine();

        System.out.print("Ingrese su estatura en metros: ");
        estatura = entrada.nextDouble();

        System.out.println("\nDATOS INGRESADOS");
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Carrera: " + carrera);
        System.out.println("Estatura: " + estatura + " m");

        entrada.close();
    }
}
package com.mycompany.estructuras;

import java.util.Scanner;

public class EJERCICIO7 {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int numero;
        int cantidad = 0;
        int suma = 0;

        System.out.print("Ingrese un número positivo o uno negativo para finalizar: ");
        numero = entrada.nextInt();

        while (numero >= 0) {
            cantidad++;
            suma += numero;

            System.out.print("Ingrese otro número positivo o uno negativo para finalizar: ");
            numero = entrada.nextInt();
        }

        System.out.println("Cantidad de números ingresados: " + cantidad);
        System.out.println("Suma total: " + suma);

        entrada.close();
    }
}
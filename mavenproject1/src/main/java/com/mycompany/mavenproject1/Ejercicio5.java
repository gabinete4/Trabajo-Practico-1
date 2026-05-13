/*
Escribe un programa que escriba la tabla de multiplicar de cualquier número entero dado por el
usuario, entre 1 y 10.
 */
package com.mycompany.mavenproject1;

/**
 * @author gabi
 */

    import java.util.Scanner;

public class Ejercicio5 {
    public static void main(String[] args) {
       
        Scanner scanner = new Scanner(System.in);
       
        System.out.print("Ingrese un numero entero entre 1 y 10: ");
        int n = scanner.nextInt();
       
        for (int i = 1; i <= 10; i++) {
            System.out.println(n + " x " + i + " = " + (n * i));
        }
       
        scanner.close();
    }
}


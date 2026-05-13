/*
Escribe un programa que escriba todos los divisores de un número n entero positivo introducido por
el usuario.
 */
package com.mycompany.mavenproject1;

/**
 * @author gabi
 */

import java.util.Scanner;

public class Ejercicio4 {    
    public static void main(String[] args) {
       
        Scanner scanner = new Scanner(System.in);
       
        System.out.print("Ingrese un numero entero positivo: ");
        int n = scanner.nextInt();
       
        for (int i = 1; i <= n; i++) {
            if (n % i == 0) {
                System.out.println(i);
            }
        }
    }
}


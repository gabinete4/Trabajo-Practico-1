/*
Escribe un programa que calcule el factorial de n donde n es un número entero mayor o igual que
cero dado por el usuario.
 */
package com.mycompany.mavenproject1;

/**
 * @author gabi
 */
import java.util.Scanner;

public class Ejercicio3 {
    public static void main(String[] args) {
     
        Scanner scanner = new Scanner(System.in);
       
        System.out.print("Ingrese un numero entero mayor o igual a cero: ");
       
            int n = scanner.nextInt();
            long factorial = 1;
               
            for (int i = 1; i <= n; i++) {
                factorial = factorial *i;
                }
               
            System.out.println("El factorial de " + n + " es: " + factorial);
    }
}


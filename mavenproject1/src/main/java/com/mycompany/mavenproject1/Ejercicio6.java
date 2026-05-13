/*
Escribe un programa que calcule la suma de todos los números múltiplos de 5 comprendidos entre
dos enteros positivos leídos por teclado
 */
package com.mycompany.mavenproject1;

/**
 * @author gabi
 */
import java.util.Scanner;

public class Ejercicio6 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("ingrese el primer numero: ");
        int num1 = scanner.nextInt();
        
        System.out.print("ingrese el segundo numero: ");
        int num2 = scanner.nextInt();

        if (num1 < 0 || num2 < 0) {
            System.out.println("Debeser posivito");
        } else {

            int inicio = Math.min(num1, num2);
            int fin = Math.max(num1, num2);
            
            int suma = 0;

            for (int i = inicio; i <= fin; i++) {
                if (i % 5 == 0) {
                    suma = suma + i;
                }
            }

            System.out.println("\n--- Resultado ---");
            System.out.println("suma de los mutiplos de 5" + suma);
        }
    }
}   


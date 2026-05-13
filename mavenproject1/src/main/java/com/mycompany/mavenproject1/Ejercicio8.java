/*
Escribe un programa que ingrese un número entero positivo N y luego N números enteros e
imprima la suma de los números que se encuentran entre el mayor de los N números leídos y el
menor de los N números leídos.
 */
package com.mycompany.mavenproject1;

/**
 *
 * @author gabi
 */

import java.util.Scanner;

public class Ejercicio8 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Cantidad de numeros: ");
        int n = scanner.nextInt();
        
        if (n <= 0) {
            System.out.println("ingrese un numero positivo");
        } else {
            System.out.print("Introduce el numero 1: ");
            int actual = scanner.nextInt();
            
            int mayor = actual;
            int menor = actual;

            for (int i = 2; i <= n; i++) {
                System.out.print("Introduce el numero " + i + ": ");
                actual = scanner.nextInt();

                if (actual > mayor) {
                    mayor = actual;
                }
                if (actual < menor) {
                    menor = actual;
                }
            }
            int sumaIntervalo = 0;
            for (int i = menor + 1; i < mayor; i++) {
                sumaIntervalo += i;
            }


            System.out.println("Numero mayor: " + mayor);
            System.out.println("Numero menor: " + menor);
            
            if (mayor == menor || mayor == menor + 1) {
                System.out.println("no hay numeros entre los N");
            } else {
                System.out.println("La suma de los números entre los num es:" + sumaIntervalo);
            }
        }
    }
}


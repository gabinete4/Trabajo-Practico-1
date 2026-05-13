/*
Escribe una aplicación que reciba como entrada un entero que contenga sólo dígitos 0 y 1 (es decir,
un entero binario), y que imprima su equivalente decimal. [Sugerencia: use los operadores residuo y
división para elegir los dígitos del número binario uno a la vez, de derecha a izquierda. En el
sistema numérico binario, el dígito más a la derecha tiene un valor posicional de 1, el siguiente
dígito a la izquierda tiene un valor posicional de 2, luego 4, luego 8, etcétera. El equivalente
decimal del número binario 1101 es 1 * 1 + 0 * 2 + 1 * 4 + 1 * 8 = 13].
 */
package com.mycompany.mavenproject1;

/**
 * @author gabi
 */
import java.util.Scanner;

public class Ejercicio11 {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese un numero binario: ");
        int binario = scanner.nextInt();

        int numero = binario;
        int decimal = 0;
        int potenciaDeDos = 1; 
        int ultimoDigito;

        while (numero > 0) {

            ultimoDigito = numero % 10;

            if (ultimoDigito == 1) {
                decimal += potenciaDeDos;
            }

            numero = numero / 10;

            potenciaDeDos = potenciaDeDos*2;
        }

        System.out.println("equivalente de " + binario + " es: " + decimal);
    }
}

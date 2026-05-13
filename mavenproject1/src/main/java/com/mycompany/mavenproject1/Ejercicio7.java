/*
Escribe el programa para un juego que consista en averiguar un número. El programa nos indicará
cada vez si el número introducido es mayor o menor que la constante almacenada que tendremos
que averiguar. Cuando se descubre el numero mostrara un mensaje de felicitación.
 */
package com.mycompany.mavenproject1;

/**
 * @author gabi
 */
import java.util.Scanner;

public class Ejercicio7 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        final int NUMERO_SECRETO = 67; 
        int intento;

        System.out.println("-Juego Adivinar-");
        System.out.println("Hay un numero secreto. Puedes adivinar cual es?");

        do {
            System.out.print("\nIntroduce tu numero: ");
            intento = scanner.nextInt();

            if (intento < NUMERO_SECRETO) {
                System.out.println("El numero secreto es mayor que " + intento);
            } else if (intento > NUMERO_SECRETO) {
                System.out.println("El numero secreto es menor que " + intento);
            } else {
                System.out.println("\nFelicitaciones!! descubriste el numero secreto: " + NUMERO_SECRETO);
            }

        } while (intento != NUMERO_SECRETO);
    }
}


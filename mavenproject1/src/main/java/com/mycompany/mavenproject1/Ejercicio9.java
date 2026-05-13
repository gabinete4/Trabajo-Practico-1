/*
Escribe una aplicación que reciba del usuario el radio de un círculo como un entero, y que imprima
el diámetro de la circunferencia y el área del círculo mediante el uso del valor de punto flotante
3.14159 para PI. También puede utilizar la constante predefinida Math.PI para el valor. Esta
constante es más precisa que el valor 3.14159. La clase Math se define en el paquete java.lang. Las
clases en este paquete se importan de manera automática, por lo que no necesita importar la clase
Math mediante la instrucción import para usarla. Use las siguientes fórmulas (r es el radio):
diámetro = 2 r
circunferencia = 2 * PI * r
área = PI * r2
 */
package com.mycompany.mavenproject1;

/**
 * @author gabi
 */

import java.util.Scanner;

public class Ejercicio9 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Introduce el radio del circulo: ");
        int radio = scanner.nextInt();

        // CALCULOS
        int diametro = 2 * radio;
        double circunferencia = 2 * Math.PI * radio;
        double area = Math.PI * (radio*radio);

        System.out.println("\n--Resultados--");
        System.out.println("Diametro: " + diametro);
        System.out.printf("Circunferencia: %f%n", circunferencia);
        System.out.printf("Area: %f%n", area);

    }
}


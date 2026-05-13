/*
Escribe un programa que tome 3 números enteros introducidos por el usuario mediante el teclado y
determine cuántos de dichos números son diferentes, el promedio, la suma de todos, el producto del
mayor por el menor y si el número restante es divisible por 3.
 */
package com.mycompany.mavenproject1;

/**
 *
 * @author gabi
 */
import java.util.Scanner;

public class Ejercicio1 {
  public static void main(String[] args) {
 
  Scanner sc = new Scanner(System.in);
 
  System.out.print("Introduce el primer numero: ");
  int n1 = sc.nextInt();
  System.out.print("Introduce el segundo numero: ");
  int n2 = sc.nextInt();
  System.out.print("Introduce el tercer numero: ");
  int n3 = sc.nextInt();
 
  int diferentes;
 
  if (n1 == n2 && n2 == n3) {
    diferentes = 1;
    } else if (n1 != n2 && n1 != n3 && n2 != n3) {
        diferentes = 3;
      } else {
        diferentes = 2;
      }
  int sumaTotal;
  float promedio;
  sumaTotal = n1+n2+n3;
  promedio = (float) (sumaTotal/3.0);
 
  int mayor = Math.max(n1, Math.max(n2, n3));
  int menor = Math.min(n1, Math.min(n2, n3));
  int productoExtremos = mayor * menor;
 
  int restante = sumaTotal - mayor - menor;
  boolean esDivisible = (restante % 3 == 0);

  System.out.println("\n--- Resultados ---");
  System.out.println("Numeros diferentes: " + diferentes);
  System.out.printf("Promedio: %f\n", promedio);
  System.out.println("Suma total: " + sumaTotal);
  System.out.println("Producto de " + mayor + " (mayor) por " + menor + " (menor): " + productoExtremos);
  
  if (esDivisible) {
      System.out.println("El número restante (" + restante + ") SÍ es divisible por 3.");
  } else {
      System.out.println("El número restante (" + restante + ") NO es divisible por 3.");
  }

  }
}

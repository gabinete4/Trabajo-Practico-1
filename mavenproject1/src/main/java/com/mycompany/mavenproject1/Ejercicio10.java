/*
Escribe una aplicación que determine el sueldo bruto para cada uno de cinco empleados. La
empresa paga la cuota normal en las primeras 40 horas de trabajo de cada empleado, y cuota y
media en todas las horas trabajadas que excedan de 40. Usted recibe una lista de los empleados de
la empresa, el número de horas que trabajó cada uno la semana pasada y la tarifa por horas de cada
empleado. Su programa debe recibir como entrada esta información para cada empleado, debe
determinar y mostrar el sueldo bruto de cada trabajador.
 */
package com.mycompany.mavenproject1;

/**
 * @author gabi
 */
import java.util.Scanner;

public class Ejercicio10 {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        
        final int TOTAL_EMPLEADOS = 5;

        for (int i = 1; i <= TOTAL_EMPLEADOS; i++) {
            System.out.println("\n--- Datos del empleado " + i + " ---");
            
            System.out.print("horas trabajadas: ");
            double horas = scanner.nextDouble();
            
            System.out.print("tarifa por hora: ");
            double tarifa = scanner.nextDouble();
            
            double sueldoBruto;

            if (horas <= 40) {
                sueldoBruto = horas * tarifa;
            } else {
                double horasNormales = 40;
                double horasExtras = horas - 40;
                
                sueldoBruto = (horasNormales * tarifa) + (horasExtras * tarifa * 1.5);
            }

            System.out.printf("El sueldo bruto del empleado %d es: $%.2f\n", i, sueldoBruto);
        }

        System.out.println("\nProceso finalizado.");
    }
}

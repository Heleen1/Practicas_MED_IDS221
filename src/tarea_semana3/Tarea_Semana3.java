/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tarea_semana3;

import java.util.ArrayList;
import java.util.Scanner;

public class Tarea_Semana3 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //Ejercicio 4
        ArrayList<String> produc = new ArrayList<>();
        ArrayList<Double> listaPrecios = new ArrayList<>();

        System.out.println("=== Registro de Compras (Ejercicio 4) ===");
        while (true) {
            System.out.print("Ingresa el nombre del producto (o escribe 'fin' para terminar): ");
            String nombre = sc.nextLine();

            if (nombre.equalsIgnoreCase("fin")) {
                break;
            }

            System.out.print("Ingresa el precio de " + nombre + ": ");
            double precio = sc.nextDouble();
            sc.nextLine();
            produc.add(nombre);
            listaPrecios.add(precio);
        }

        System.out.println("\n=== Detalle de la Compra ===");
        double precioapagar = 0;

        for (int i = 0; i < produc.size(); i++) {
            System.out.println("- " + produc.get(i) + ": $" + listaPrecios.get(i));
            precioapagar += listaPrecios.get(i);
        }

        System.out.println("----------------------------");
        System.out.println("Total a pagar: $" + precioapagar);
        System.out.println("\n");

        //Ejercicio 5
        System.out.println("=== Calificacion de Estudiantes (Ejercicio 5)===");
        System.out.print("¿Cuántas calificaciones deseas ingresar?: ");
        int cant = sc.nextInt();

        if (cant <= 0) {
            System.out.println("La cantidad de estudiantes debe ser mayor a 0.");
            sc.close();
            return;
        }

        double[] calificaciones = new double[cant];

        for (int i = 0; i < cant; i++) {
            System.out.print("Ingresa la calificacion del estudiante " + (i + 1) + ": ");
            calificaciones[i] = sc.nextDouble();
        }

        double suma = 0;
        double max = calificaciones[0];
        double min = calificaciones[0];

        for (int i = 0; i < calificaciones.length; i++) {
            suma += calificaciones[i];

            if (calificaciones[i] > max) {
                max = calificaciones[i];
            }
            if (calificaciones[i] < min) {
                min = calificaciones[i];
            }
        }

        double promedio = suma / cant;
        System.out.println("\n=== Resultados Estadísticos ===");
        System.out.printf("Promedio de calificaciones: %.2f\n", promedio);
        System.out.println("Calificacion más alta: " + max);
        System.out.println("Calificacion más baja: " + min);
        System.out.println("\n");

        //EJERCICIO 6
        System.out.println("------------------------");
        System.out.println("GASTOS MENSUALES");
        System.out.println("------------------------");

        ArrayList<String> gastos = new ArrayList<>();
        ArrayList<Double> montos = new ArrayList<>();

        double total = 0;

        System.out.print("¿Cuantos gastos desea registrar? ");
        int cantidad = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < cantidad; i++) {
            System.out.println(" ");
            System.out.print("Descripcion del gasto: ");
            String descripcion = sc.nextLine();

            System.out.print("Monto del gasto: ");
            double monto = sc.nextDouble();
            sc.nextLine();

            gastos.add(descripcion);
            montos.add(monto);

            total = total + monto;
        }

        System.out.println("\nREGISTRO DE GASTOS");

        for (int i = 0; i < gastos.size(); i++) {
            System.out.println(gastos.get(i) + " - $" + montos.get(i));
        }

        System.out.println("Total gastado: $" + total);

        //EJERCICIO 7
        System.out.println("\n------------------------");
        System.out.println("INVENTARIO DE PRODUCTOS");
        System.out.println("------------------------");

        Object[][] productos = new Object[5][3];

        double totalInventario = 0;

        for (int i = 0; i < 5; i++) {

            System.out.print("\nIngrese el nombre del producto: ");
            productos[i][0] = sc.nextLine();

            System.out.print("Ingrese el precio: ");
            productos[i][1] = sc.nextDouble();

            System.out.print("Ingrese la cantidad: ");
            productos[i][2] = sc.nextInt();
            sc.nextLine();
        }

        System.out.println("\n------------------------");
        System.out.println("INVENTARIO");
        System.out.println("------------------------");

        for (int i = 0; i < 5; i++) {

            String nombre = (String) productos[i][0];
            double precio = (double) productos[i][1];
            int cantidadProductos = (int) productos[i][2];

            double valor = precio * cantidadProductos;

            System.out.println(nombre + " - Precio: $" + precio
                    + " - Cantidad: " + cantidadProductos);

            totalInventario = totalInventario + valor;
        }

        System.out.println("------------------------");
        System.out.println("Valor total del inventario: $" + totalInventario);
    }

}

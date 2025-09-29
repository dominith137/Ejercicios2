package org.usil.view;

import java.util.InputMismatchException;
import java.util.Scanner;

public class ConsoleView {
    private final Scanner scanner = new Scanner(System.in);

    public int mostrarMenuPrincipal() {
        System.out.println("Seleccione el tipo de combo base:");
        System.out.println("1) Hamburguesa");
        System.out.println("2) Pollo");
        System.out.println("3) Vegetariano");
        System.out.print("Opción: ");
        return leerOpcion(1, 3);
    }

    public int mostrarMenuBebida() {
        System.out.println("Seleccione la bebida:");
        System.out.println("1) Cola");
        System.out.println("2) Limonada");
        System.out.println("3) Agua");
        System.out.print("Opción: ");
        return leerOpcion(1, 3);
    }

    public int mostrarMenuAcompanamiento() {
        System.out.println("Seleccione el acompañamiento:");
        System.out.println("1) Papas fritas");
        System.out.println("2) Ensalada");
        System.out.println("3) Aros de cebolla");
        System.out.print("Opción: ");
        return leerOpcion(1, 3);
    }

    public int mostrarMenuExtra() {
        System.out.println("Seleccione el extra:");
        System.out.println("1) Queso");
        System.out.println("2) Tocino");
        System.out.println("3) Salsa extra");
        System.out.print("Opción: ");
        return leerOpcion(1, 3);
    }

    public void mostrarResumen(String resumen) {
        System.out.println("\n===== Resumen del pedido =====");
        System.out.println(resumen);
        System.out.println("==============================\n");
    }

    private int leerOpcion(int min, int max) {
        while (true) {
            try {
                int opcion = Integer.parseInt(scanner.nextLine());
                if (opcion >= min && opcion <= max) {
                    return opcion;
                }
            } catch (NumberFormatException | InputMismatchException ignored) {
            }
            System.out.print("Entrada inválida. Ingrese un número entre " + min + " y " + max + ": ");
        }
    }
}


package com.ejercicios;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        CuentaBancaria cuenta = new CuentaBancaria();

        int opcion;

        do {
            System.out.println("\n=== MENÚ ===");
            System.out.println("1 - Depositar dinero");
            System.out.println("2 - Ver saldo");
            System.out.println("3 - Procesar documentos");
            System.out.println("4 - Mostrar config sistema");
            System.out.println("0 - Salir");
            System.out.print("Elegí una opción: ");

            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("Monto a depositar: ");
                    double monto = sc.nextDouble();
                    cuenta.depositar(monto);
                    break;

                case 2:
                    System.out.println("Saldo actual: " + cuenta.getSaldo());
                    break;

                case 3:
                    Documento doc1 = new Factura();
                    Documento doc2 = new Recibo();

                    doc1.procesar();
                    doc2.procesar();
                    break;

                case 4:
                    SistemaGestor.mostrarMax();
                    break;

                case 0:
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opción inválida");
            }

        } while (opcion != 0);

        sc.close();
    }
}

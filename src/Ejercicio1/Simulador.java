package Ejercicio1;

import java.util.Scanner;

public class Simulador {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Navegador<String> navegador = new Navegador<>("https://google.com");

        while (true) {
            System.out.println("\nOpciones: \n[1] Visitar nueva vista \n[2] Retroceder \n[3] Avanzar \n[4] Mostrar actual \n[5] Historial \n[0] Salir");
            System.out.print("Elige una opción: ");
            String opcion = scanner.nextLine();

            switch (opcion) {
                case "1":
                    System.out.print("Ingresa nombre de la nueva vista (ej: https://github.com): ");
                    String nueva = scanner.nextLine();
                    navegador.visitar(nueva);
                    break;
                case "2":
                    navegador.retroceder();
                    break;
                case "3":
                    navegador.avanzar();
                    break;
                case "4":
                    navegador.mostrarActual();
                    break;
                case "5":
                    navegador.mostrarHistorial();
                    break;
                case "0":
                    System.out.println("Saliendo...");
                    return;
                default:
                    System.out.println("Opción inválida.");
            }
        }
    }
}

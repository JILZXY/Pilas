package Ejercicio2;

import java.util.Scanner;

public class Simulador2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        EditorTexto editor = new EditorTexto();

        while (true) {
            System.out.println("\nOpciones: \n[1] Agregar texto \n[2] Eliminar texto \n[3] Deshacer \n[4] Rehacer \n[5] Mostrar \n[0] Salir");
            System.out.print("Elige una opción: ");
            String opcion = scanner.nextLine();

            switch (opcion) {
                case "1":
                    System.out.print("Texto a agregar: ");
                    String texto = scanner.nextLine();
                    editor.agregarTexto(texto);
                    break;
                case "2":
                    System.out.print("Cantidad de caracteres a eliminar: ");
                    int cantidad = Integer.parseInt(scanner.nextLine());
                    editor.eliminarUltimos(cantidad);
                    break;
                case "3":
                    editor.deshacer();
                    break;
                case "4":
                    editor.rehacer();
                    break;
                case "5":
                    editor.mostrarContenido();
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

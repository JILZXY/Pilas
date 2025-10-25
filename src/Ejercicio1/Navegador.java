package Ejercicio1;

import java.util.Stack;

public class Navegador<T> {
    private Stack<T> backStack = new Stack<>();
    private Stack<T> forwardStack = new Stack<>();
    private T actual;

    public Navegador(T inicio) {
        this.actual = inicio;
        System.out.println("Inicio en: " + actual);
    }

    public void visitar(T nuevaVista) {
        if (actual != null) {
            backStack.push(actual);
        }
        actual = nuevaVista;
        forwardStack.clear();
        mostrarEstado("Visitando nueva vista");
    }

    public void retroceder() {
        if (!backStack.isEmpty()) {
            forwardStack.push(actual);
            actual = backStack.pop();
            mostrarEstado("Retrocediendo");
        } else {
            System.out.println("No hay vistas anteriores.");
        }
    }

    public void avanzar() {
        if (!forwardStack.isEmpty()) {
            backStack.push(actual);
            actual = forwardStack.pop();
            mostrarEstado("Avanzando");
        } else {
            System.out.println("No hay vistas siguientes. Puedes crear una nueva.");
        }
    }

    public void mostrarActual() {
        System.out.println("Vista actual: " + actual);
    }

    private void mostrarEstado(String accion) {
        System.out.println(accion);
        mostrarActual();
    }

    public void mostrarHistorial() {
        System.out.println("Historial atrás: " + backStack);
        System.out.println("Historial adelante: " + forwardStack);
    }

}

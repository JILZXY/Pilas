package Ejercicio2;

import java.util.Stack;

public class EditorTexto {
    private String contenido = "";
    private Stack<String> undoStack = new Stack<>();
    private Stack<String> redoStack = new Stack<>();

    public void agregarTexto(String texto) {
        guardarEstado();
        contenido += texto;
        redoStack.clear();
        mostrarEstado("Texto agregado");
    }

    public void eliminarUltimos(int cantidad) {
        if (cantidad <= contenido.length()) {
            guardarEstado();
            contenido = contenido.substring(0, contenido.length() - cantidad);
            redoStack.clear();
            mostrarEstado("Texto eliminado");
        } else {
            System.out.println("No se puede eliminar más caracteres de los que existen.");
        }
    }

    public void deshacer() {
        if (!undoStack.isEmpty()) {
            redoStack.push(contenido);
            contenido = undoStack.pop();
            mostrarEstado("Deshacer");
        } else {
            System.out.println("No hay acciones para deshacer.");
        }
    }

    public void rehacer() {
        if (!redoStack.isEmpty()) {
            undoStack.push(contenido);
            contenido = redoStack.pop();
            mostrarEstado("Rehacer");
        } else {
            System.out.println("No hay acciones para rehacer.");
        }
    }

    public void mostrarContenido() {
        System.out.println("Contenido actual: \"" + contenido + "\"");
    }

    private void guardarEstado() {
        undoStack.push(contenido);
    }

    private void mostrarEstado(String accion) {
        System.out.println(accion);
        mostrarContenido();
    }
}

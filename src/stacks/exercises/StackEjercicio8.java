package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

// Diagnóstico de delimitadores. Retorna el índice del primer error o -1 si no hay errores.
public class StackEjercicio8 {

    private int diagnosticarDelimitadores(String texto) {
        if (texto == null) {
            throw new IllegalArgumentException("El texto no puede ser nulo");
        }

        Deque<Character> aperturas = new ArrayDeque<>();

        for (int i = 0; i < texto.length(); i++) {
            char c = texto.charAt(i);
            if (c == '(' || c == '[' || c == '{') {
                aperturas.push(c);
            } else if (c == ')' || c == ']' || c == '}') {
                if (aperturas.isEmpty()) {
                    return i;
                }
                char tope = aperturas.pop();
                if (!coinciden(tope, c)) {
                    return i;
                }
            }
        }

        return aperturas.isEmpty() ? -1 : texto.length();
    }

    private boolean coinciden(char apertura, char cierre) {
        return (apertura == '(' && cierre == ')')
                || (apertura == '[' && cierre == ']')
                || (apertura == '{' && cierre == '}');
    }

    public void run() {
        System.out.println("\n--- Ejercicio 3.08: Diagnóstico de delimitadores ---");

        String[] pruebas = {
            "([)]",
            "a)",
            "a(",
            "{[]}",
            "((x + y)" // Caso adicional
        };

        for (String entrada : pruebas) {
            System.out.println("\"" + entrada + "\" -> " + diagnosticarDelimitadores(entrada));
        }
    }
}
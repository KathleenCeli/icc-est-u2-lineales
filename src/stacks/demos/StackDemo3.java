package stacks.demos;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackDemo3 {

    private static int evaluar(String expresion) {
        if (expresion == null || expresion.isBlank()) {
            throw new IllegalArgumentException("Expresión vacía");
        }

        Deque<Integer> pila = new ArrayDeque<>();
        for (String elemento : expresion.strip().split("\\s+")) { //divide la expresión en tokens usando espacios como delimitadores
            if (!elemento.equals("+") && !elemento.equals("-")
                    && !elemento.equals("*") && !elemento.equals("/")) {
                pila.push(Integer.parseInt(elemento)); //si el token no es un operador, se asume que es un número y se convierte a entero
                continue;
            }

            if (pila.size() < 2) {
                throw new IllegalArgumentException("Operandos insuficientes");
            }

            int derecho = pila.pop();
            int izquierdo = pila.pop();
            int resultado;

            switch (elemento) { //remplaza if para reducir la complejidad ciclomática y mejorar la legibilidad
                case "+":
                    resultado = izquierdo + derecho;
                    break;
                case "-":
                    resultado = izquierdo - derecho;
                    break;
                case "*":
                    resultado = izquierdo * derecho;
                    break;
                default:
                    if (derecho == 0) {
                        throw new IllegalArgumentException("División por cero");
                    }
                    resultado = izquierdo / derecho;
            }
            pila.push(resultado);
        }

        if (pila.size() != 1) {
            throw new IllegalArgumentException("Operandos sobrantes");
        }
        return pila.pop();
    }

    public void run() {
        System.out.println("\n=== Demo 3: Evaluación de expresiones posfijas ===");
        String[] entradas = {
            "8 3 - 2 *",
            "7 2 /",
            "-4 2 *",
            "5",
            "2 +",
            "2 3",
            "4 0 /",
            "x"
        };

        for (String entrada : entradas) {
            try {
                int resultado = evaluar(entrada);
                System.out.println(entrada + " -> " + resultado);
            } catch (NumberFormatException e) {
                System.out.println(entrada + " -> Error: NumberFormatException (token inválido)");
            } catch (IllegalArgumentException e) {
                System.out.println(entrada + " -> Error: " + e.getMessage());
            }
        }
    }
}
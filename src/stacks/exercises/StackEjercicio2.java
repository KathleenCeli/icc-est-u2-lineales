package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

//Inversión de caracteres
public class StackEjercicio2 {

    private String reverse(String text) {
        if (text == null) {
            throw new IllegalArgumentException("La cadena no puede ser nula");
        }
        Deque<Character> pila = new ArrayDeque<>();

        for (int i = 0; i < text.length(); i++) {
            pila.push(text.charAt(i)); //obtengo el caracter en la posición i y lo agrego a la pila
        }

        StringBuilder invertida = new StringBuilder(text.length());

        while (!pila.isEmpty()) { //mientras la pila no esté vacía, voy sacando los caracteres y agregándolos al StringBuilder
            invertida.append(pila.pop());
        }
        return invertida.toString();
    }

    public void run() {

        System.out.println("\n--- Ejercicio 3.02: Inversión de caracteres ---");

        String[] pruebas = {
            "Java",
            "a b",
            "",
            "Pilas2026" // Caso adicional
        };

        for (String entrada : pruebas) {
            String salida = reverse(entrada);
            String etiquetaEntrada = entrada.isEmpty() ? "(cadena vacía)" : "\"" + entrada + "\"";
            String etiquetaSalida = salida.isEmpty() ? "(cadena vacía)" : "\"" + salida + "\"";
            System.out.println(etiquetaEntrada + " -> " + etiquetaSalida);
        }
    }
}
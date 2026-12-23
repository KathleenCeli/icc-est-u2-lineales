package stacks.demos;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackDemo2 {

    private static String invertirPalabras(String texto) {
        String limpio = texto.strip();//quitar espacios al inicio y al final
        if (limpio.isEmpty()) {
            return "";
        }

        Deque<String> pila = new ArrayDeque<>();
        for (String palabra : limpio.split("\\s+")) { //divide el texto en palabras usando espacios como delimitadores
            pila.push(palabra);
        }

        StringBuilder resultado = new StringBuilder();
        while (!pila.isEmpty()) {
            if (resultado.length() > 0) {
                resultado.append(" ");
            }
            resultado.append(pila.pop());
        }
        return resultado.toString();
    }

    public void run() {
        System.out.println("\n--- Demo 2: Inversión del orden de palabras ---");
        try {
            String[] entradas = {
                "Java usa pilas",
                "uno dos tres",
                " uno   dos ",
                "Java",
                "",
                "   "
            };

            for (String entrada : entradas) {
                String salida = invertirPalabras(entrada);
                String textoEntrada = entrada.trim().isEmpty() ? " " : entrada;
                String textoSalida = salida.isEmpty() ? "cadena vacía" : salida;
                System.out.println(textoEntrada + " -> " + textoSalida);
            }
        } catch (Exception e) {
            System.out.println("Error en Demo 2: " + e.getMessage());
        }
    }
}
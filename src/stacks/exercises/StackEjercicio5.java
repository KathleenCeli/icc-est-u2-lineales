package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

// Conversión de un número decimal a binario.
public class StackEjercicio5 {

    private String decimalABinario(int numero) {
        if (numero < 0) {
            throw new IllegalArgumentException("El número debe ser no negativo");
        }
        if (numero == 0) {
            return "0";
        }

        Deque<Integer> residuos = new ArrayDeque<>();
        int actual = numero;
        while (actual > 0) {
            residuos.push(actual % 2);
            actual /= 2;
        }

        StringBuilder binario = new StringBuilder();
        while (!residuos.isEmpty()) {
            binario.append(residuos.pop());
        }
        return binario.toString();
    }

    public void run() {
        System.out.println("\n--- Ejercicio 3.05: Conversión decimal a binario ---");

        int[] pruebas = {13, 8, 0, 25 // Caso adicional
        };

        for (int n : pruebas) {
            System.out.println(n + " -> " + decimalABinario(n));
        }
    }
}
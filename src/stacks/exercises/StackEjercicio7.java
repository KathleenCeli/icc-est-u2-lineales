package stacks.exercises;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.List;

// Eliminación de un valor conservando el orden de los elementos restantes. Retorna la cantidad de elementos eliminados.
public class StackEjercicio7 {

    private int eliminarValor(Deque<Integer> pila, int objetivo) {
        Deque<Integer> auxiliar = new ArrayDeque<>();
        int eliminados = 0;

        while (!pila.isEmpty()) {
            int actual = pila.pop();
            if (actual == objetivo) {
                eliminados++;
            } else {
                auxiliar.push(actual);
            }
        }

        while (!auxiliar.isEmpty()) {
            pila.push(auxiliar.pop());
        }

        return eliminados;
    }

    private Deque<Integer> crearPila(int... elementosBaseATope) {
        Deque<Integer> pila = new ArrayDeque<>();
        for (int n : elementosBaseATope) {
            pila.push(n);
        }
        return pila;
    }

    private String formatearBaseATope(Deque<Integer> pila) {
        List<Integer> lista = new ArrayList<>(pila);
        Collections.reverse(lista);
        return lista.toString();
    }

    public void run() {
        System.out.println("\n--- Ejercicio 3.07: Eliminación de un valor ---");

        // Caso 1: [2, 4, 2, 7]; 2 -> [4, 7]; 2
        Deque<Integer> p1 = crearPila(2, 4, 2, 7);
        int e1 = eliminarValor(p1, 2);
        System.out.println("[2, 4, 2, 7]; obj=2 -> Estado final: " + formatearBaseATope(p1) + "; Eliminados: " + e1);

        // Caso 2: [1, 3]; 8 -> [1, 3]; 0
        Deque<Integer> p2 = crearPila(1, 3);
        int e2 = eliminarValor(p2, 8);
        System.out.println("[1, 3]; obj=8 -> Estado final: " + formatearBaseATope(p2) + "; Eliminados: " + e2);

        // Caso 3: [5, 5]; 5 -> []; 2
        Deque<Integer> p3 = crearPila(5, 5);
        int e3 = eliminarValor(p3, 5);
        System.out.println("[5, 5]; obj=5 -> Estado final: " + formatearBaseATope(p3) + "; Eliminados: " + e3);

        // Caso adicional: [1, 4, 4, 9, 4]; 4 -> [1, 9]; 3
        Deque<Integer> p4 = crearPila(1, 4, 4, 9, 4);
        int e4 = eliminarValor(p4, 4);
        System.out.println("[1, 4, 4, 9, 4]; obj=4 (extra) -> Estado final: " + formatearBaseATope(p4) + "; Eliminados: " + e4);
    }
}
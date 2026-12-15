package stacks.exercises;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Deque;
import java.util.List;

//Retirar hasta k elementos y retornar un arreglo en orden de extracción. Si k supera el tamaño, 
// retirar únicamente los disponibles. No modificar la pila cuando k sea cero.

public class StackEjercicio3 {

    private int[] extraerUltimosK(Deque<Integer> pila, int k) {
        if (k < 0) {
            throw new IllegalArgumentException("k no puede ser negativo");
        }
        int cantidad = Math.min(k, pila.size());
        int[] extraidos = new int[cantidad];
        for (int i = 0; i < cantidad; i++) {
            extraidos[i] = pila.pop();
        }
        return extraidos;
    }

    private Deque<Integer> crearPila(int... elementosBaseATope) { //... (varargs) puede recibir cualquier cantidad de enteros 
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
        System.out.println("\n--- Ejercicio 3.03: Extracción de los últimos k elementos ---");

        // Caso 1: [1, 2, 3]; k = 2 -> [3, 2]; [1]
        Deque<Integer> p1 = crearPila(1, 2, 3);
        int[] r1 = extraerUltimosK(p1, 2);
        System.out.println("[1, 2, 3]; k=2 -> Retorno: " + Arrays.toString(r1) + "; Estado final: " + formatearBaseATope(p1));

        // Caso 2: [1]; k = 5 -> [1]; []
        Deque<Integer> p2 = crearPila(1);
        int[] r2 = extraerUltimosK(p2, 5);
        System.out.println("[1]; k=5 -> Retorno: " + Arrays.toString(r2) + "; Estado final: " + formatearBaseATope(p2));

        // Caso 3: [1]; k = 0 -> []; [1]
        Deque<Integer> p3 = crearPila(1);
        int[] r3 = extraerUltimosK(p3, 0);
        System.out.println("[1]; k=0 -> Retorno: " + Arrays.toString(r3) + "; Estado final: " + formatearBaseATope(p3));

        // Caso adicional: [10, 20, 30, 40]; k = 3 -> [40, 30, 20]; [10]
        Deque<Integer> p4 = crearPila(10, 20, 30, 40);
        int[] r4 = extraerUltimosK(p4, 3);
        System.out.println("[10, 20, 30, 40]; k=3 (extra) -> Retorno: " + Arrays.toString(r4) + "; Estado final: " + formatearBaseATope(p4));
    }
}
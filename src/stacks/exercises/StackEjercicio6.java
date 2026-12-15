package stacks.exercises;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.List;

//Copia independiente de una pila. 
// La copia debe tener los mismos elementos en el mismo orden, pero ser una instancia diferente.
public class StackEjercicio6 {

    private Deque<Integer> copiarPila(Deque<Integer> original) {
        
        Deque<Integer> auxiliar = new ArrayDeque<>();
        Deque<Integer> copia = new ArrayDeque<>();

        while (!original.isEmpty()) {
            auxiliar.push(original.pop());
        }

        while (!auxiliar.isEmpty()) {
            int valor = auxiliar.pop();
            original.push(valor);
            copia.push(valor);
        }

        return copia;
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
        System.out.println("\n--- Ejercicio 3.06: Copia independiente de una pila ---");

        // Caso 1: [1, 2, 3]
        Deque<Integer> p1 = crearPila(1, 2, 3);
        Deque<Integer> c1 = copiarPila(p1);
        System.out.println("Entrada [1, 2, 3] -> Original: " + formatearBaseATope(p1) + " | Copia: " + formatearBaseATope(c1));

        // Caso 2: []
        Deque<Integer> p2 = crearPila();
        Deque<Integer> c2 = copiarPila(p2);
        System.out.println("Entrada [] -> Original: " + formatearBaseATope(p2) + " | Copia: " + formatearBaseATope(c2));

        // Caso 3: [5, 5]
        Deque<Integer> p3 = crearPila(5, 5);
        Deque<Integer> c3 = copiarPila(p3);
        System.out.println("Entrada [5, 5] -> Original: " + formatearBaseATope(p3) + " | Copia: " + formatearBaseATope(c3));

        // Caso adicional: verificar independencia modificando la copia
        Deque<Integer> p4 = crearPila(9, 8, 7);
        Deque<Integer> c4 = copiarPila(p4);
        c4.pop();
        c4.push(99);
        System.out.println("Independencia [9, 8, 7] (extra) -> Original intacta: " + formatearBaseATope(p4) + " | Copia modificada: " + formatearBaseATope(c4));
    }
}
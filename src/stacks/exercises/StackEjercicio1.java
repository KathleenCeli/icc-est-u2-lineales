package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

//Registro de números (push, peek, pop, size con manejo de pila vacía).
public class StackEjercicio1 {

    private String consultarTope(Deque<Integer> pila) {
        return pila.isEmpty() ? "Pila vacía" : String.valueOf(pila.peek());
    }

    private String extraer(Deque<Integer> pila) {
        return pila.isEmpty() ? "Pila vacía" : String.valueOf(pila.pop());
    }

    public void run() {
        System.out.println("\n--- Ejercicio 3.01: Registro de números ---");

        // Caso 1: push 4, push 7, peek, pop, size -> 7, 7, 1
        Deque<Integer> pila1 = new ArrayDeque<>();
        pila1.push(4);
        pila1.push(7);
        String c1Peek = consultarTope(pila1);
        String c1Pop = extraer(pila1);
        int c1Size = pila1.size();
        System.out.println("Caso 1 [push 4, push 7, peek, pop, size] -> " + c1Peek + ", " + c1Pop + ", " + c1Size);

        // Caso 2: pop, peek en pila vacía -> Pila vacía, Pila vacía
        Deque<Integer> pila2 = new ArrayDeque<>();
        String c2Pop = extraer(pila2);
        String c2Peek = consultarTope(pila2);
        System.out.println("Caso 2 [pop, peek en pila vacía] -> " + c2Pop + ", " + c2Peek);

        // Caso adicional: push 10, pop, pop, size -> 10, Pila vacía, 0
        Deque<Integer> pila3 = new ArrayDeque<>();
        pila3.push(10);
        String c3Pop1 = extraer(pila3);
        String c3Pop2 = extraer(pila3);
        System.out.println("Caso extra [push 10, pop, pop, size] -> " + c3Pop1 + ", " + c3Pop2 + ", " + pila3.size());
    }
}
package queue;

import java.util.ArrayDeque;
import java.util.Comparator;
import java.util.Deque;
import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;

import modelo.Persona;

public class QueueEjemplos {

    public QueueEjemplos() {
        runEjemplo1();
        runEjemplo2();
        runEjemplo3();
        runEjemplo4();
    }
    
    private void runEjemplo4() {
        Queue<Persona> colaFifo = new ArrayDeque<>();
        Queue<Persona> colaPrioridad = new PriorityQueue<>(
            Comparator.comparingInt(Persona::edad)
            .thenComparing(Persona::nombre).reversed()); //comparador para ordenar por edad;

        //crear un arreglo de personas para agregar a las colas
        Persona[] personas = {new Persona(1, "Carlos", 25),
                            new Persona(2, "Ana", 18), 
                            new Persona(3, "David", 21),
                            new Persona(4, "Juan", 25)
                            };
         for(Persona p : personas) {
            colaFifo.offer(p);
            colaPrioridad.offer(p);
        }
        while(!colaFifo.isEmpty()) { 
            System.out.println("Fifo: " + colaFifo.poll() + " - "); 
        }
        System.out.println();
        System.out.println(colaPrioridad.peek());
       /* while(!colaPrioridad.isEmpty()) {
            System.out.println("Prioridad: " + colaPrioridad.poll() + " - ");
        }
        System.out.println();
        */
    }

    private void runEjemplo3() {
        Queue<Integer> colaFifo = new ArrayDeque<>();
        Queue<Integer> colaPrioridad = new PriorityQueue<>();

        for(int n : new int[]{8, 2, 5}) {
            colaFifo.offer(n);
            colaPrioridad.offer(n);
        }
        //sacar a todos los items de las colas hasta que sea vacia
        while(!colaFifo.isEmpty()) { //mientras la cola no este vacia
            System.out.print(colaFifo.poll() + " - "); //saca el primer elemento de la cola y lo imprime
        }
        System.out.println();
        while(!colaPrioridad.isEmpty()) {
            System.out.print(colaPrioridad.poll() + " - ");
        }
        System.out.println();
    }

    private void runEjemplo2() {
        //no se puede usar el método pop() en una cola, ya que este método es específico de las pilas.
        //En su lugar, se debe usar poll() para eliminar el primer elemento de la cola.
        Deque<Integer> colaArrayDeque = new ArrayDeque<>();
        colaArrayDeque.offerLast(8);
        colaArrayDeque.pop();
    }

    private void runEjemplo1() {
        //cola con LinkedList es doblemente enlazada
        Queue<Integer> colaLinkedList = new LinkedList<>();

        //cola tipo ArrayDeque 
        Queue<Integer> colaArrayDeque = new ArrayDeque<>();

        //agrega o encola un item al final de la cola
        colaLinkedList.offer(10);
        colaLinkedList.offer(20);
        colaLinkedList.offer(30);

        colaArrayDeque.offer(10);
        colaArrayDeque.offer(20);
        colaArrayDeque.offer(30);

        //elimina el primer elemento de la cola
        colaLinkedList.poll(); 
        colaArrayDeque.poll(); 
        

        System.out.println(colaLinkedList.peek()); //muestra el primer elemento de la cola sin eliminarlo
        System.out.println(colaArrayDeque.peek()); //muestra el primer elemento de la cola sin eliminarlo
    }
}

package queue.ejercicios;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

/**
 * QueueEjercicio3
 */
public class QueueEjercicio3 {

    public QueueEjercicio3() {
        ArrayList<Integer[]> listas = new ArrayList<>();
        listas.add(new Integer[]{10,20,30,40});
        listas.add(new Integer[]{ 1, 2, 3 });
        listas.add(new Integer[]{});

        Queue<Integer> queue1 = new ArrayDeque<>(List.of(listas.get(0)));
        System.out.println("original: " + queue1);
        rotar(queue1, 20);
        System.out.println("Rotada: " + queue1);

        Queue<Integer> queue2 = new ArrayDeque<>(List.of(listas.get(1)));
        System.out.println("original: " + queue2);
        rotar(queue2, 4);
        System.out.println("Rotada: " + queue2);

        Queue<Integer> queue3 = new ArrayDeque<>(List.of(listas.get(2)));
        System.out.println("original: " + queue3);
        rotar(queue3, 5);
        System.out.println("Rotada: " + queue3);
        
    }

    private void rotar(Queue<Integer> queues, int i) {
        if (i < 0)
            return;

        if (queues.isEmpty())
            return;
        i = i % queues.size(); // para reducir el tiempo de ejecucion y no rote tants veces innecesariamente
        for(int j = 0; j < i; j++) {
            int valor = queues.poll(); // obtiene y saca el primer valor de la cola
            queues.offer(valor); //el valor sacado se lo ingresa al final
        }
    }
    

}

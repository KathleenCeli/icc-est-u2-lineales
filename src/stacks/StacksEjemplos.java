package stacks;

import java.util.Stack;

import modelo.Persona;

public class StacksEjemplos {

    public StacksEjemplos() {
        runEjemplo1();
        runEjemplo2();
        runEjemplo3();
        System.out.println("Validador: " + runEjemplo4());  
    }
    
    private boolean runEjemplo4() {
    System.out.println("\nEjemplo 4: Validador");
    String c = "(()[]";
    //Crea una pila
    Stack<Character> s = new Stack<>();

    //Recorre la cadena de caracteres
    for (char ch : c.toCharArray()) { //convierte el string en un arreglo de caracteres 
        //verifica que sea un caracter de apertura
        if (ch == '(' || ch == '[' || ch == '{') {
            //lo agrega a la pila
            s.push(ch);
            //verifica que sea un caracter de cierre
        } else if (ch == ')' || ch == ']' || ch == '}') {
            //verifica que la pila no esté vacía, si llegó a un cierre sin tener una apertura previa

            if (s.isEmpty()) { //metodo de las colecciones de java, verifica si la pila está vacía, devuelve true si está vacía y false si no lo está
                
                //Retorna false inmediatamente porque la expresión es inválida
                return false;
            }
            //Saca el último caracter de apertura de la pila
            char u = s.pop();
            //Verifica que el caracter de apertura y cierre sean del mismo tipo
            if (esMismoTipo(u, ch)) {
                //Si son del mismo tipo, continúa con la siguiente iteración
                continue;
                //Si no son del mismo tipo, retorna false porque la expresión es inválida
            } else {
                return false;
            }
        }
    }
    //Si la pila está vacía, significa que todos los caracteres de apertura tienen su correspondiente cierre
    return s.isEmpty();
    
    }

    private boolean esMismoTipo(char apertura, char cierre) {
        //Verifica si el caracter de apertura y cierre son del mismo tipo
        return (apertura == '(' && cierre == ')')
            || (apertura == '[' && cierre == ']')
            || (apertura == '{' && cierre == '}');
    }


    private void runEjemplo3() {
        System.out.println("\nEjemplo 3: Stack de objetos");
        Stack<Persona> stack = new Stack<>();

        stack.push(new Persona(1,"Juan", 20));   
        stack.push(new Persona(2,"Maria", 22)); 
        stack.push(new Persona(3,"Ana", 24));
        stack.push(new Persona(4,"Pedro", 25));
        stack.push(new Persona(5,"Juan", 30));

        System.out.println("Pila:\t " + stack);
        //lo elimina pero se guarda al ultimo Juan
        Persona p = stack.pop();
        //elimina a Pedro
        stack.pop();
        //Elimina a Ana pero la imprime
        System.out.println(stack.pop());
        //Muestra a Maria pero no la elimina
        Persona p2 = stack.peek();
        //Agrega al ultimo Juan 
        stack.push(p);
        System.out.println("Tamaño\t" + stack.size());  
    }

    private void runEjemplo1() {
        System.out.println("Ejemplo 1: Stack con arreglo");

        int[] stack = new int[5];
        int size = 0;
        stack[size++] = 10;
        stack[size++] = 20;
        stack[size++] = 30;

        //Peek
        System.out.println("Top: " + stack[size - 1]);

        //Pop
        int value = stack[--size];
        System.out.println("saqué -> " + value);
        System.out.println("New Top -> " + stack[size - 1]);
        System.out.println("Tamaño -> " + size);
        System.out.println("Tamaño -> " + stack.length);
    }

    private void runEjemplo2() {
        System.out.println("\nEjemplo 2: Stack");
        Stack<Integer> stack = new Stack<>();

        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);
        stack.push(50);

        System.out.println("Tamaño:\t " + stack.size());
        System.out.println("Tope:\t " + stack.peek());
        System.out.println("Tamaño:\t " + stack.size());
        System.out.println("Tope:\t " + stack.pop());
        System.out.println("Tamaño:\t " + stack.size());
        System.out.println("Tope:\t " + stack);
    }

}

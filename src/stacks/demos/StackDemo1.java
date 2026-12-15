package stacks.demos;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackDemo1 {

    private static void verificar(boolean correcto) {
        if (!correcto) {
            throw new AssertionError("Verificación fallida");
        }
    }

    private static boolean estaBalanceado(String texto) {
        Deque<Character> pila = new ArrayDeque<>();
        String apertura = "([{";
        String cierre = ")]}";

        for (char c : texto.toCharArray()) {
            if (apertura.indexOf(c) >= 0) {
                pila.push(c);
            } else if (cierre.indexOf(c) >= 0) {
                int tipo = cierre.indexOf(c);
                if (pila.isEmpty() || pila.pop() != apertura.charAt(tipo)) {
                    return false;
                }
            }
        }
        return pila.isEmpty();
    }

    public void run() {
        System.out.println("--- Demo 1: Validación de delimitadores ---");
        try {
            String[] entradas = { "([])", "([)]", "", "(", ")", "a{b[c]}" };
            boolean[] esperados = { true, false, true, false, false, true };

            for (int i = 0; i < entradas.length; i++) {
                verificar(estaBalanceado(entradas[i]) == esperados[i]);
                String textoMostrar = entradas[i].isEmpty() ? "(cadena vacía)" : entradas[i];
                System.out.println(textoMostrar + " -> " + (estaBalanceado(entradas[i]) ? "válido" : "inválido"));
            }
        } catch (AssertionError | Exception e) {
            System.out.println("Error en Demo 1: " + e.getMessage());
        }
    }
}

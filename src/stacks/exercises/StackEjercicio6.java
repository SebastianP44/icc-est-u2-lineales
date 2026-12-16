package stacks.exercises;

import java.util.*;

public class StackEjercicio6 {

    static int eliminar(Deque<Integer> pila, int objetivo) {
        Deque<Integer> aux = new ArrayDeque<>();
        int n = 0;
        while (!pila.isEmpty()) {
            int v = pila.pop();
            if (v == objetivo) n++;
            else aux.push(v);
        }
        while (!aux.isEmpty()) pila.push(aux.pop());
        return n;
    }

    public void run() {
        System.out.println("\n--- 3.07 Eliminación de un valor ---");
        caso(new int[]{2, 4, 2, 7}, 2, "[4, 7]; 2");
        caso(new int[]{1, 3}, 8, "[1, 3]; 0");
        caso(new int[]{5, 5}, 5, "[]; 2");
        caso(new int[]{3, 1, 3, 2, 3}, 3, "[1, 2]; 3");
    }

    private void caso(int[] datos, int objetivo, String esperado) {
        Deque<Integer> p = new ArrayDeque<>();
        for (int x : datos) p.push(x);
        int n = eliminar(p, objetivo);
        ver(Arrays.toString(datos) + ", objetivo " + objetivo, esperado, estado(p) + "; " + n);
    }

    private static List<Integer> estado(Deque<Integer> p) {
        List<Integer> l = new ArrayList<>();
        p.descendingIterator().forEachRemaining(l::add);
        return l;
    }

    private static void ver(String caso, Object esperado, Object obtenido) {
        System.out.println("  " + caso + " -> " + obtenido
                + (esperado.toString().equals(obtenido.toString()) ? "  OK" : "  FALLO (esperado: " + esperado + ")"));
    }
}
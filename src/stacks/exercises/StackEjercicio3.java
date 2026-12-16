package stacks.exercises;

import java.util.*;

public class StackEjercicio3 {

    static int[] extraer(Deque<Integer> pila, int k) {
        if (k < 0) throw new IllegalArgumentException("k negativo");
        int[] r = new int[Math.min(k, pila.size())];
        for (int i = 0; i < r.length; i++) r[i] = pila.pop();
        return r;
    }

    public void run() {
        System.out.println("\n--- 3.03 Extracción de los últimos k elementos ---");
        caso(new int[]{1, 2, 3}, 2, "[3, 2]; [1]");
        caso(new int[]{1}, 5, "[1]; []");
        caso(new int[]{1}, 0, "[]; [1]");
        caso(new int[]{4, 5, 6, 7}, 3, "[7, 6, 5]; [4]");
    }

    private void caso(int[] datos, int k, String esperado) {
        Deque<Integer> p = new ArrayDeque<>();
        for (int x : datos) p.push(x);
        ver(Arrays.toString(datos) + ", k=" + k, esperado, Arrays.toString(extraer(p, k)) + "; " + estado(p));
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
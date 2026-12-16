package stacks.exercises;

import java.util.*;

public class StackEjercicio5 {

    static Deque<Integer> copiar(Deque<Integer> original) {
        Deque<Integer> aux = new ArrayDeque<>(), copia = new ArrayDeque<>();
        while (!original.isEmpty()) aux.push(original.pop());
        while (!aux.isEmpty()) {
            int v = aux.pop();
            original.push(v);
            copia.push(v);
        }
        return copia;
    }

    public void run() {
        System.out.println("\n--- 3.06 Copia independiente de una pila ---");
        caso(1, 2, 3);
        caso();
        caso(5, 5);
        caso(7, 8, 9, 10);
    }

    private void caso(int... datos) {
        Deque<Integer> o = new ArrayDeque<>();
        for (int x : datos) o.push(x);
        Deque<Integer> c = copiar(o);
        String e = Arrays.toString(datos);
        ver(e, e + " / " + e, estado(o) + " / " + estado(c));
    }

    private static List<Integer> estado(Deque<Integer> p) {
        List<Integer> l = new ArrayList<>();
        p.descendingIterator().forEachRemaining(l::add);
        return l;
    }

    private static void ver(String caso, Object esperado, Object obtenido) {
        System.out.println("  " + caso + " (original / copia) -> " + obtenido
                + (esperado.toString().equals(obtenido.toString()) ? "  OK" : "  FALLO (esperado: " + esperado + ")"));
    }
}
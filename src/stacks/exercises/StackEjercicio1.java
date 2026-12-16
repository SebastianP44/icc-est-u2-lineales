package stacks.exercises;

import java.util.*;

public class StackEjercicio1 {

    static String procesar(String... ops) {
        Deque<Integer> pila = new ArrayDeque<>();
        List<String> salida = new ArrayList<>();
        for (String op : ops) {
            String[] p = op.split(" ");
            if (p[0].equals("push")) pila.push(Integer.parseInt(p[1]));
            else if (p[0].equals("size")) salida.add("" + pila.size());
            else if (pila.isEmpty()) salida.add("Pila vacía");
            else salida.add("" + (p[0].equals("pop") ? pila.pop() : pila.peek()));
        }
        return String.join(", ", salida);
    }

    public void run() {
        System.out.println("\n--- 3.01 Registro de números ---");
        ver("push 4, push 7, peek, pop, size", "7, 7, 1", procesar("push 4", "push 7", "peek", "pop", "size"));
        ver("pop, peek en pila vacía", "Pila vacía, Pila vacía", procesar("pop", "peek"));
        ver("push 1, pop, pop, size", "1, Pila vacía, 0", procesar("push 1", "pop", "pop", "size"));
    }

    private static void ver(String caso, Object esperado, Object obtenido) {
        System.out.println("  " + caso + " -> " + obtenido
                + (esperado.toString().equals(obtenido.toString()) ? "  OK" : "  FALLO (esperado: " + esperado + ")"));
    }
}
package stacks.exercises;

import java.util.*;

public class StackEjercicio7 {

    static int[] dias(int[] t) {
        int[] r = new int[t.length];
        Deque<Integer> idx = new ArrayDeque<>();
        for (int i = 0; i < t.length; i++) {
            while (!idx.isEmpty() && t[idx.peek()] < t[i]) {
                int j = idx.pop();
                r[j] = i - j;
            }
            idx.push(i);
        }
        return r;
    }

    public void run() {
        System.out.println("\n--- 3.12 Temperaturas futuras ---");
        caso(new int[]{30, 25, 28, 35}, "[3, 1, 1, 0]");
        caso(new int[]{20, 20, 21}, "[2, 1, 0]");
        caso(new int[]{30, 20, 10}, "[0, 0, 0]");
        caso(new int[]{}, "[]");
        caso(new int[]{73, 74, 75, 71, 69, 72, 76, 73}, "[1, 1, 4, 2, 1, 1, 0, 0]");
    }

    private void caso(int[] t, String esperado) {
        ver(Arrays.toString(t), esperado, Arrays.toString(dias(t)));
    }

    private static void ver(String caso, Object esperado, Object obtenido) {
        System.out.println("  " + caso + " -> " + obtenido
                + (esperado.toString().equals(obtenido.toString()) ? "  OK" : "  FALLO (esperado: " + esperado + ")"));
    }
}
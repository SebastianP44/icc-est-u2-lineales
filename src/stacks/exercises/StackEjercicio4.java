package stacks.exercises;

import java.util.*;

public class StackEjercicio4 {

    static String aBinario(int n) {
        if (n < 0) throw new IllegalArgumentException("Se requiere n >= 0");
        if (n == 0) return "0";
        Deque<Integer> residuos = new ArrayDeque<>();
        for (; n > 0; n /= 2) residuos.push(n % 2);
        StringBuilder sb = new StringBuilder();
        while (!residuos.isEmpty()) sb.append(residuos.pop());
        return sb.toString();
    }

    public void run() {
        System.out.println("\n--- 3.05 Conversión decimal a binario ---");
        ver("13", "1101", aBinario(13));
        ver("8", "1000", aBinario(8));
        ver("0", "0", aBinario(0));
        ver("255", "11111111", aBinario(255));
    }

    private static void ver(String caso, Object esperado, Object obtenido) {
        System.out.println("  " + caso + " -> " + obtenido
                + (esperado.toString().equals(obtenido.toString()) ? "  OK" : "  FALLO (esperado: " + esperado + ")"));
    }
}
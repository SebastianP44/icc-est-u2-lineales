package stacks.exercises;

import java.util.*;

public class StackEjercicio2 {

    static String reverse(String text) {
        Deque<Character> pila = new ArrayDeque<>();
        for (char c : text.toCharArray()) {
            if (c > 127) throw new IllegalArgumentException("Solo ASCII");
            pila.push(c);
        }
        StringBuilder sb = new StringBuilder();
        while (!pila.isEmpty()) sb.append(pila.pop());
        return sb.toString();
    }

    public void run() {
        System.out.println("\n--- 3.02 Inversión de caracteres ---");
        ver("Java", "avaJ", reverse("Java"));
        ver("a b", "b a", reverse("a b"));
        ver("cadena vacía", "", reverse(""));
        ver("Hola Mundo", "odnuM aloH", reverse("Hola Mundo"));
    }

    private static void ver(String caso, Object esperado, Object obtenido) {
        System.out.println("  " + caso + " -> \"" + obtenido + "\""
                + (esperado.toString().equals(obtenido.toString()) ? "  OK" : "  FALLO (esperado: " + esperado + ")"));
    }
}
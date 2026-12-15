package stacks.demos;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackDemo2 {

    static void check(boolean ok) {
        if (!ok) {
            throw new AssertionError("Verificación fallida");
        }
    }

    static String reverse(String text) {
        String clean = text.strip();
        if (clean.isEmpty()) {
            return "";
        }

        Deque<String> stack = new ArrayDeque<>();
        for (String word : clean.split("\\s+")) {
            stack.push(word);
        }

        StringBuilder result = new StringBuilder();
        while (!stack.isEmpty()) {
            if (result.length() > 0) {
                result.append(" ");
            }
            result.append(stack.pop());
        }
        return result.toString();
    }

    public static void run() {
        System.out.println("\nDemo 2 -> Inversion del orden de palabras");

        String[] inputs = { "Java usa pilas", "uno dos tres", "uno dos", "Java", "", "   " };
        String[] expected = { "pilas usa Java", "tres dos uno", "dos uno", "Java", "", "" };

        for (int i = 0; i < inputs.length; i++) {
            String result = reverse(inputs[i]);
            check(result.equals(expected[i]));
            System.out.println("\"" + inputs[i] + "\" -> \"" + result + "\"");
        }
    }
}
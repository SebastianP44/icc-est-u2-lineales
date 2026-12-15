package stacks.demos;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackDemo3 {

    static void check(boolean ok) {
        if (!ok) {
            throw new AssertionError("Verificación fallida");
        }
    }

    static int evaluate(String expression) {
        if (expression.isBlank()) {
            throw new IllegalArgumentException("Expresión vacía");
        }
        Deque<Integer> stack = new ArrayDeque<>();
        for (String token : expression.strip().split("\\s+")) {
            if (!token.equals("+") && !token.equals("-")
                    && !token.equals("*") && !token.equals("/")) {
                stack.push(Integer.parseInt(token));
                continue;
            }
            if (stack.size() < 2) {
                throw new IllegalArgumentException("Operandos insuficientes");
            }
            int right = stack.pop();
            int left = stack.pop();
            int result;
            switch (token) {
                case "+": result = left + right; break;
                case "-": result = left - right; break;
                case "*": result = left * right; break;
                default:
                    if (right == 0) {
                        throw new IllegalArgumentException("División por cero");
                    }
                    result = left / right;
            }
            stack.push(result);
        }
        if (stack.size() != 1) {
            throw new IllegalArgumentException("Operandos sobrantes");
        }
        return stack.pop();
    }
    private static void expectValue(String expression, int expected) {
        int result = evaluate(expression);
        check(result == expected);
        System.out.println("\"" + expression + "\" -> " + result);
    }
    private static void expectError(String expression, Class<? extends RuntimeException> type, String message) {
        try {
            int result = evaluate(expression);
            throw new AssertionError("Se esperaba " + type.getSimpleName() + " para \"" + expression + "\" y se obtuvo " + result);
        } catch (RuntimeException e) {
            check(e.getClass() == type);
            if (message != null) {
                check(message.equals(e.getMessage()));
            }
            System.out.println("\"" + expression + "\" -> " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }

    public static void run() {
        System.out.println("\nDemo 3 -> Evaluacion de expresiones posfijas");

        expectValue("8 3 - 2 *", 10);
        expectValue("7 2 /", 3);
        expectValue("-4 2 *", -8);
        expectValue("5", 5);

        expectError("2 +", IllegalArgumentException.class, "Operandos insuficientes");
        expectError("2 3", IllegalArgumentException.class, "Operandos sobrantes");
        expectError("4 0 /", IllegalArgumentException.class, "División por cero");
        expectError("x", NumberFormatException.class, null);
    }
}
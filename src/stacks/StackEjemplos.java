package stacks;

import java.util.Stack;

import models.Person;

public class StackEjemplos {
    public StackEjemplos(){
        // runEjemplo1();
        // runEjemplo2();
        // runEjemplo3();
        // runEjemplo4();
        
        
    }
    private void runEjemplo4() {
        System.out.println("\nE4 -> Validador de signos ");
        String[] expresiones = {
                "(a+b)",
                "(a+b}",
                "[a+b)",
                "{(a)+(a+b)}",
                "{(a)+(a+b)]",
                "([a]+{a+b})",
                "([a+{a+b})"
        };

        for (String expresion : expresiones) {
            System.out.println(expresion + " -> "
                    + (isValidExpression(expresion) ? "TRUE" : "FALSE"));
        }
    }

    private boolean isValidExpression(String expression) {
        Stack<Character> stack = new Stack<>();

        for (char character : expression.toCharArray()) {
            if (character == '(' || character == '[' || character == '{') {
                stack.push(character);
            } else if (character == ')' || character == ']' || character == '}') {
                if (stack.isEmpty()) {
                    return false;
                }

                char opening = stack.pop();
                if (!isMatchingPair(opening, character)) {
                    return false;
                }
            }
        }

        return stack.isEmpty();
    }

    private boolean isMatchingPair(char opening, char closing) {
        return (opening == '(' && closing == ')')
                || (opening == '[' && closing == ']')
                || (opening == '{' && closing == '}');
    }
        
    private void runEjemplo3() {
        System.out.println( "\nE3 ->Stack de Obetos");
        Stack<Person> stack = new Stack<>();
        stack.push(new Person(1, "Juan", 20));
        stack.push(new Person(2, "Maria", 22));
        stack.push(new Person(3, "Ana", 24));
        stack.push(new Person(4, "Pedro", 25));
        stack.push(new Person(5, "Juan", 30));
    
        System.out.println("Pila\t" + stack);
        Person p = stack.pop();
        stack.pop();
        System.out.println(stack.pop());
        Person p2 = stack.peek();
        stack.push(p);
        System.out.println("Tamanio\t" + stack.size());


        
    }

    private void runEjemplo2() {
        System.out.println("\nE2 ->Stack");
        Stack<Integer> stack = new Stack<>();
        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);
        System.out.println("Tamanio\t" + stack.size());
        System.out.println("Tope\t" + stack.peek());
        System.out.println("Tamanio\t" + stack.size());
        System.out.println("Tope\t" + stack.pop());
        System.out.println("Tamanio\t" + stack.size());
        System.out.println("Pila\t" + stack);
    }
    private void runEjemplo1(){
        System.out.println("E1 - Stack con arreglo");

        int[] stack = new int[5];
        int size = 0;
        stack[size++] = 10;
        stack[size++] = 20;
        stack[size++] = 30;

        //Peek
        System.out.println("Top: " + stack[size -1]);

        //Pop
        int value = stack[--size];
        System.out.println("Saque el numero " + value);
        System.out.println("New top " + stack[size -1]);
        System.out.println("Tamanio " + stack.length);
    }
}

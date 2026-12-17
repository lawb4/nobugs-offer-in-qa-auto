package expressjava.practice8.training.programs;

import java.util.ArrayDeque;
import java.util.Deque;

public class BracketsOrder {

    public boolean verify(String input) {
        Deque<Character> brackets = new ArrayDeque<>();

        for (int i = 0; i < input.length(); i++) {
            char bracket = input.charAt(i);
            switch (bracket) {
                case '(', '[', '{': {
                    brackets.addFirst(bracket);
                    break;
                }
                case ')', ']', '}': {
                    if (brackets.isEmpty()) {
                        return false;
                    }
                    switch (bracket) {
                        case ')': {
                            if (!brackets.peekFirst().equals('(')) return false;
                            break;
                        }
                        case ']': {
                            if (!brackets.peekFirst().equals('[')) return false;
                            break;
                        }
                        case '}': {
                            if (!brackets.peekFirst().equals('{')) return false;
                            break;
                        }
                    }
                    brackets.removeFirst();
                }
            }
        }
        return brackets.isEmpty();
    }

    public static void main(String[] args) {
        BracketsOrder bracketsOrder = new BracketsOrder();
        System.out.println(bracketsOrder.verify("{[()]}")); // true
        System.out.println(bracketsOrder.verify("()[]{}")); // true
        System.out.println(bracketsOrder.verify("([)]")); // false
        System.out.println(bracketsOrder.verify("(])")); // false
        System.out.println(bracketsOrder.verify("{[()]")); // false
        System.out.println(bracketsOrder.verify("]")); // false
        System.out.println(bracketsOrder.verify("")); // true
    }
}

package expressjava.practice8.homework.apps;

import java.util.ArrayDeque;
import java.util.Deque;

public class BracketsOrder {

    public boolean verify(String bracketsSequence) {
        Deque<Character> brackets = new ArrayDeque<>();

        for (int i = 0; i < bracketsSequence.length(); i++) {
            char bracket = bracketsSequence.charAt(i);

            switch (bracket) {
                case '(', '[', '{': {
                    brackets.offerFirst(bracket);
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
        System.out.println(bracketsOrder.verify("(")); // false
        System.out.println(bracketsOrder.verify("{[()]}")); // true
        System.out.println(bracketsOrder.verify("()[]{}")); // true
        System.out.println(bracketsOrder.verify("([)]")); // false
        System.out.println(bracketsOrder.verify("]")); // false
        System.out.println(bracketsOrder.verify("[}]")); // false
    }
}

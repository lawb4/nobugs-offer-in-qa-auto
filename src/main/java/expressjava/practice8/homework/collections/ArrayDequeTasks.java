package expressjava.practice8.homework.collections;

import java.util.ArrayDeque;
import java.util.Deque;

public class ArrayDequeTasks {
    public static void main(String[] args) {
        task1();
        task2();
        task3();
    }

    public static void task1() {
        Deque<Integer> deque = new ArrayDeque<>();

        for (int i = 0; i < 5; i++) {
            deque.add(i);
        }
        System.out.println(deque);
    }

    public static void task2() {
        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = 0; i < 5; i++) {
            stack.add(i);
        }

        while (!stack.isEmpty()) {
            System.out.println(stack.pollLast());
        }
    }

    public static void task3() {
        Deque<Integer> deque = new ArrayDeque<>();

        for (int i = 1; i < 4; i++) {
            deque.add(i);
        }
        System.out.println(deque);

        deque.addFirst(0);
        System.out.println(deque);

        deque.addLast(4);
        System.out.println(deque);

        deque.pollFirst();
        System.out.println(deque);

        deque.pollLast();
        System.out.println(deque);
    }
}

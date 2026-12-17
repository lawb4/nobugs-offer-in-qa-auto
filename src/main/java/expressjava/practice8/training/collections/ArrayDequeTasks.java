package expressjava.practice8.training.collections;

import java.util.ArrayDeque;

public class ArrayDequeTasks {
    public static void main(String[] args) {
        task1();
        task2();
        task3();
    }

    public static void task1() {
        ArrayDeque<Integer> deque = new ArrayDeque<>();
        for (int i = 0; i < 5; i++) {
            deque.add(i);
        }
        System.out.println(deque);
    }

    public static void task2() {
        ArrayDeque<Integer> stack = new ArrayDeque<>();
        for (int i = 0; i < 5; i++) {
            stack.add(i);
        }

        while (!stack.isEmpty()) {
            System.out.println(stack.pollLast());
        }
    }

    public static void task3() {
        ArrayDeque<Integer> deque = new ArrayDeque<>();
        for (int i = 0; i < 5; i++) {
            deque.add(i);
        }
        deque.addFirst(-1);
        deque.addLast(5);
        System.out.println(deque);
        deque.pollFirst();
        deque.pollLast();
        System.out.println(deque);
    }
}

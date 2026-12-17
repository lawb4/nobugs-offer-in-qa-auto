package expressjava.practice8.training.collections;

import java.util.Deque;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Queue;

public class LinkedListTasks {
    public static void main(String[] args) {
        task1();
        task2();
        task3();
        task4();
        task5();
    }

    public static void task1() {
        List<String> str = new LinkedList<>();
        str.add("s1");
        str.add("s2");
        str.add("s3");
        str.add("s4");
        str.add("s5");
        System.out.println(str);
    }

    public static void task2() {
        Queue<String> tasks = new LinkedList<>();
        tasks.add("task1");
        tasks.add("task2");
        tasks.add("task3");
        while (!tasks.isEmpty()) {
            tasks.poll();
        }
        System.out.println(tasks);
    }

    public static void task3() {
        Deque<String> str = new LinkedList<>(List.of("str1", "str2", "str3"));
        System.out.println(str.getFirst());
        System.out.println(str.getLast());
    }

    public static void task4() {
        List<Integer> ints = new LinkedList<>();
        int sum = 0;
        for (int i = 0; i < 10; i++) {
            ints.add(i);
            sum += i;
        }
        System.out.println(sum);
    }

    public static void task5() {
        List<Integer> ints = new LinkedList<>(List.of(1, 2, 3, 4, 5));
        ListIterator<Integer> listIterator = ints.listIterator();

        while (listIterator.hasNext()) {
            System.out.printf("%d ", listIterator.next());
        }
        System.out.println();
        while (listIterator.hasPrevious()) {
            System.out.printf("%d ", listIterator.previous());
        }
    }
}

package expressjava.practice8.homework.collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class ArrayListTasks {
    public static void main(String[] args) {
        task1();
        task2();
        task3();
        task4();
        task5();
    }

    public static void task1() {
        List<Integer> ints = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5));
        ints.add(6);
        System.out.println(ints);
    }

    public static void task2() {
        List<Integer> ints = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5));

        for (Integer num : ints) {
            if (num % 2 == 0) {
                System.out.printf("%d ", num);
            }
        }
    }

    public static void task3() {
        List<String> str = new ArrayList<>(Arrays.asList("a", "c1", "b300", "programming", "w4999", "u52", "z"));
        str.sort(Comparator.comparingInt(String::length));
        System.out.println(str.getLast());
    }

    public static void task4() {
        List<Integer> ints = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5));

        int sum = 0;
        for (int i = 0; i < ints.size(); i++) {
            sum += ints.get(i);
        }

        System.out.println(sum);
    }

    public static void task5() {
        List<Integer> ints = new ArrayList<>(Arrays.asList(4, 2, 5, 3, 1));
        System.out.println(Collections.max(ints));
    }
}

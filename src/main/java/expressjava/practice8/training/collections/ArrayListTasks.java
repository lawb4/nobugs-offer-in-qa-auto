package expressjava.practice8.training.collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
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
        List<Integer> ints = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10));
        for (Integer num : ints) {
            if (num % 2 == 0) {
                System.out.printf("%d ", num);
            }
        }
    }

    public static void task3() {
        List<String> str = new ArrayList<>();
        str.add("1");
        str.add("12345");
        str.add("12");
        str.add("123");
        Collections.sort(str);
        System.out.println(str.getLast());
    }

    public static void task4() {
        List<Integer> ints = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5));
        int sum = 0;
        for (Integer num : ints) {
            sum += num;
        }
        System.out.println(sum);
    }

    public static void task5() {
        List<Integer> ints = new ArrayList<>(Arrays.asList(3, 1, 2, 5, 4));
        Collections.sort(ints);
        System.out.println(ints.getLast());
    }
}

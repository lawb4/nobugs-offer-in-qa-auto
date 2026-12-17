package expressjava.practice8.training.collections;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class HashSetTasks {
    public static void main(String[] args) {
        task1();
        task2();
        System.out.println(task3(new ArrayList<>(List.of("1", "2", "2", "3"))));
        task4();
    }

    public static void task1() {
        Set<Integer> ints = new HashSet<>(Set.of(1, 2, 3, 4, 5));
        System.out.println(ints);
    }

    public static void task2() {
        Set<Integer> ints = new HashSet<>();
        for (int i = 0; i < 10; i++) {
            ints.add(i);
        }
        System.out.println(ints.contains(4));
        System.out.println(ints.contains(2027));
    }

    public static Set<String> task3(List<String> list) {
        return new HashSet<>(list);
    }

    public static void task4() {
        Set<String> names = new HashSet<>(Set.of("Ivan", "Yegor", "Alex", "Rita"));

        if (names.contains("Yegor")) {
            System.out.println("This Set contains my name.");
        }
    }
}

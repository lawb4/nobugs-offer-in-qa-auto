package expressjava.practice8.homework.collections;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class HashSetTasks {
    public static void main(String[] args) {
        task1();
        task2();
        List<String> list = new ArrayList<>(List.of("s1", "s2", "s3", "s2"));
        System.out.println(task3(list));
        task4();
    }

    public static void task1() {
        Set<Integer> ints = new HashSet<>(Set.of(1, 2, 3, 4, 5));
        ints.add(4);
        System.out.println(ints);
    }

    public static void task2() {
        Set<Integer> ints = new HashSet<>(Set.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10));
        int target = 7;

        System.out.println("Содержится ли число " + target + " в данном HashSet? " + ints.contains(target));
    }

    public static Set<String> task3(List<String> list) {
        return new HashSet<>(list);
    }

    public static void task4() {
        Set<String> names = new HashSet<>(Set.of(
                "Alex",
                "Yegor",
                "Viktor",
                "Jake"
        ));

        String myName = "Yegor";
        if (names.contains(myName)) {
            System.out.println("HashSet содержит моё имя");
        } else {
            System.out.println("Имя отсутствует в HashSet");
        }
    }
}

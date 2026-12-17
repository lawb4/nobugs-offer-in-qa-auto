package expressjava.practice8.training.collections;

import java.util.LinkedHashSet;
import java.util.Set;

public class LinkedHashSetTasks {
    public static void main(String[] args) {
        task1();
        Set<String> set = new LinkedHashSet<>();
        System.out.println(task2(set, "String")); // true
        System.out.println(task2(set, "String")); // false
    }

    public static void task1() {
        Set<String> str = new LinkedHashSet<>();
        for (int i = 0; i < 5; i++) {
            str.add("s" + i);
        }
        System.out.println(str);
    }

    public static boolean task2(Set<String> set, String element) {
        return set.add(element);
    }
}

package expressjava.practice8.homework.collections;

import java.util.LinkedHashSet;
import java.util.Set;

public class LinkedHashSetTasks {
    public static void main(String[] args) {
        task1();
        Set<String> set = new LinkedHashSet<>();
        task2(set, "s1");
        System.out.println(set); // [s1]
        task2(set, "s2");
        System.out.println(set); // [s1, s2]
        task2(set, "s1");
        System.out.println(set); // [s1, s2]
    }

    public static void task1() {
        Set<String> str = new LinkedHashSet<>();

        str.add("s3");
        str.add("s2");
        str.add("s2");
        str.add("s5");
        str.add("s4");

        System.out.println(str);
    }

    public static void task2(Set<String> set, String str) {
        set.add(str);
    }
}

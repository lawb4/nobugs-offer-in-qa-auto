package expressjava.practice8.homework.collections;

import java.util.LinkedHashSet;

public class LinkedHashSetTasks {
    public static void main(String[] args) {
        task1();
        LinkedHashSet<String> set = new LinkedHashSet<>();
        task2(set, "s1");
        System.out.println(set); // [s1]
        task2(set, "s2");
        System.out.println(set); // [s1, s2]
        task2(set, "s1");
        System.out.println(set); // [s1, s2]
    }

    public static void task1() {
        LinkedHashSet<String> str = new LinkedHashSet<>();

        str.add("s3");
        str.add("s2");
        str.add("s2");
        str.add("s5");
        str.add("s4");

        System.out.println(str);
    }

    public static void task2(LinkedHashSet<String> set, String str) {
        set.add(str);
    }
}

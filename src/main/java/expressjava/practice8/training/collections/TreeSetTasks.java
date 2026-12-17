package expressjava.practice8.training.collections;

import java.util.Set;
import java.util.TreeSet;

public class TreeSetTasks {
    public static void main(String[] args) {
        task1();

        Set<Integer> set2 = new TreeSet<>();
        System.out.println(task2(set2, 10)); // true
        System.out.println(task2(set2, 10)); // false

        TreeSet<Integer> set3 = new TreeSet<>(Set.of(2, 5, 8, 12));
        task3(set3, 8);
    }

    public static void task1() {
        Set<Integer> set = new TreeSet<>(Set.of(2, 5, 4, 1, 3));
        System.out.println(set);
    }

    public static boolean task2(Set<Integer> set, Integer num) {
        return set.add(num);
    }

    public static void task3(TreeSet<Integer> set, Integer target) {
        Integer higher = set.higher(target);
        Integer lower = set.lower(target);
        System.out.printf("Closest higher number is %d.\nClosest lower number is %d.", higher, lower);
    }
}

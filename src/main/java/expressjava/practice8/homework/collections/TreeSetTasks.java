package expressjava.practice8.homework.collections;

import java.util.NavigableSet;
import java.util.Set;
import java.util.TreeSet;

public class TreeSetTasks {
    public static void main(String[] args) {
        task1();
        Set<Integer> set2 = new TreeSet<>(Set.of(2, 5, 4, 3, 1));
        task2(set2, 6);
        task2(set2, 1);
        System.out.println(set2);
        NavigableSet<Integer> set3 = new TreeSet<>(Set.of(2, 5, 4, 3, 1));
        task3(set3, 3);
    }

    public static void task1() {
        Set<Integer> set = new TreeSet<>(Set.of(2, 5, 4, 3, 1));
        System.out.println(set);
    }

    public static void task2(Set<Integer> set, int num) {
        set.add(num);
    }

    public static void task3(NavigableSet<Integer> set, int target) {
        Integer higher = set.higher(target);
        Integer lower = set.lower(target);

        System.out.printf("Ближайшее большее число = %d.\nБлижайшее меньшее число = %d.\n",
                higher, lower);
    }
}

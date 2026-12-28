package expressjava.practice8.homework.collections;

import java.util.PriorityQueue;
import java.util.Queue;

public class PriorityQueueTasks {
    public static void main(String[] args) {
        task1();
    }

    public static void task1() {
        Queue<Integer> queue = new PriorityQueue<>();

        queue.add(2);
        queue.add(1);
        queue.add(5);
        queue.add(4);
        queue.add(3);

        while (!queue.isEmpty()) {
            System.out.println(queue.poll());
        }
    }
}

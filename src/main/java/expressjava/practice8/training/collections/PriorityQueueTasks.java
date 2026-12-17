package expressjava.practice8.training.collections;

import java.util.PriorityQueue;

public class PriorityQueueTasks {
    public static void main(String[] args) {
        task1();
    }

    public static void task1() {
        PriorityQueue<Integer> queue = new PriorityQueue<>();
        for (int i = 0; i < 5; i++) {
            queue.add(i);
        }

        while (!queue.isEmpty()) {
            System.out.println(queue.poll());
        }
    }
}

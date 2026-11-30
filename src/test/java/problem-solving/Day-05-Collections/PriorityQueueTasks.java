package practice.problem_solving.day_05_collections;
/*
 * Q10. Priority Queue – Process Tasks – Moderate
 *
 * Problem:
 * Process tasks by highest priority first. For equal priorities,
 * process the smaller task ID first. Use a PriorityQueue and
 * Comparator.
 *
 * Input:
 * N followed by task ID and priority pairs
 *
 * Expected Output:
 * Task IDs in processing order
 *
 * Test Case 1:
 * Input:
 * 4
 * 10 2
 * 5 3
 * 8 3
 * 2 1
 * Output: 5 8 10 2
 *
 * Test Case 2:
 * Input:
 * 3
 * 9 1
 * 3 3
 * 7 2
 * Output: 3 7 9
 */

import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Scanner;

class QueuedTask {
    private final int id;
    private final int priority;

    QueuedTask(int id, int priority) {
        this.id = id;
        this.priority = priority;
    }

    public int getId() {
        return id;
    }

    public int getPriority() {
        return priority;
    }
}

public class PriorityQueueTasks {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        Queue<QueuedTask> tasks = new PriorityQueue<>(
                Comparator.comparingInt(QueuedTask::getPriority).reversed()
                        .thenComparingInt(QueuedTask::getId));
        for (int i = 0; i < size; i++) {
            tasks.add(new QueuedTask(sc.nextInt(), sc.nextInt()));
        }

        StringBuilder output = new StringBuilder();
        while (!tasks.isEmpty()) {
            if (output.length() > 0) {
                output.append(' ');
            }
            output.append(tasks.remove().getId());
        }
        System.out.println(output);
        sc.close();
    }
}

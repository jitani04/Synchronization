/**
 * Round-Robin scheduling algorithm.
 */
import java.util.*;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class RR implements Algorithm {
    private Queue<Task> taskQueue;
    private int timeQuantum;

    // Constructor takes a list of tasks and the time quantum
    public RR(List<Task> queue, int timeQuantum) {
        this.taskQueue = new LinkedList<>(queue);
        this.timeQuantum = timeQuantum;
    }

    @Override
    public void schedule() {
        while (!taskQueue.isEmpty()) {
            Task task = pickNextTask();
            if (task != null) {
                runTask(task);
            }
        }
    }

    private void runTask(Task task) {
        int burstTime = task.getBurst();
        if (burstTime > timeQuantum) {
            // If burst time is more than quantum, run for quantum time and then re-queue
            CPU.run(task, timeQuantum);
            task.setBurst(burstTime - timeQuantum);
            taskQueue.add(task);
        } else {
            // If burst time is less than or equal to quantum, run the task to completion
            CPU.run(task, burstTime);
            System.out.println("Task finished: " + task.getName() + "\n");
        }
    }

    @Override
    public Task pickNextTask() {
        return taskQueue.poll();
    }
}

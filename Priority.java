
/**
 * Priority scheduling algorithm.
 */
import java.util.*;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Comparator;

public class Priority implements Algorithm {
    private PriorityQueue<Task> taskQueue;

    // Constructor takes a list of tasks
    public Priority(List<Task> tasks) {
        // Initializing the PriorityQueue with a custom comparator for Task priorities
        this.taskQueue = new PriorityQueue<>(Comparator.comparingInt(Task::getPriority).reversed());
        this.taskQueue.addAll(tasks);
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
        // Run the task for its entire burst time
        CPU.run(task, task.getBurst());
        System.out.println("Task finished: " + task.getName() + "\n");
    }

    @Override
    public Task pickNextTask() {
        // Retrieves and removes the head of the queue (the highest priority task)
        return taskQueue.poll();
    }
}

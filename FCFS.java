/**
 * FCFS (First-Come, First-Served) scheduling algorithm.
 */
import java.util.*;
import java.util.List;
import java.util.Queue;
import java.util.LinkedList;

public class FCFS implements Algorithm {
    private Queue<Task> taskQueue;

    // Constructor takes a list of tasks
    public FCFS(List<Task> tasks) {
        this.taskQueue = new LinkedList<>(tasks);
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
        // Retrieves and removes the head of the queue (the next task)
        return taskQueue.poll();
    }
}

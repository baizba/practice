package taskscheduler;

import java.util.Comparator;
import java.util.PriorityQueue;

public class TaskScheduler {

    private final PriorityQueue<Task> taskQueue = new PriorityQueue<>(Comparator.comparingLong(Task::getExecutionTimestamp));

    public void schedule(Runnable task, long delayMillis) {
        taskQueue.add(new Task(task, delayMillis));
    }

    public void executePendingTasks() {
        long currentTimestamp = System.currentTimeMillis();

        while (!taskQueue.isEmpty()) {
            //peak gets highest prio element without removing it
            Task highestPrioTask = taskQueue.peek();

            //since tasks are now ordered, if the first is not die then no other is due so we can stop
            if (!highestPrioTask.isDue(currentTimestamp)) {
                return;
            }

            //poll removes the highest prio element
            taskQueue.poll().execute();
        }
    }
}
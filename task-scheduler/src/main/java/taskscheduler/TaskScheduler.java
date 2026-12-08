package taskscheduler;

import java.util.Comparator;
import java.util.PriorityQueue;

public class TaskScheduler {

    //volatile needed because executor might never see when isRunning gets changed back to stop
    //but it will always see initial change to true because that happens before executor threads is started
    private volatile boolean isRunning = false;

    private final PriorityQueue<Task> taskQueue = new PriorityQueue<>(Comparator.comparingLong(Task::getExecutionTimestamp));

    private final Thread automaticExecutor = new Thread(() -> {
        while (isRunning) {
            try {
                TaskScheduler.this.executePendingTasks();
                Thread.sleep(10);
            } catch (Exception e) {
                isRunning = false;
                throw new RuntimeException(e);
            }
        }
    });

    public synchronized void schedule(Runnable task, long delayMillis) {
        taskQueue.add(new Task(task, delayMillis));
    }

    /**
     * Executes all pending tasks that are due.
     * This method depends on manual execution for tasks to run
     */
    public void executePendingTasks() {
        long currentTimestamp = System.currentTimeMillis();

        while (true) {
            Task highestPrioTask;

            synchronized (this) {
                //peak gets highest prio element without removing it
                highestPrioTask = taskQueue.peek();

                //if queue is empty, return
                if (highestPrioTask == null) {
                    return;
                }

                //since tasks are now ordered, if the first is not due then no other is due so we can stop
                if (!highestPrioTask.isDue(currentTimestamp)) {
                    return;
                }

                //poll removes the highest prio element
                highestPrioTask = taskQueue.poll();
            }

            //if we reached here and found a task, execute it
            if (highestPrioTask != null) {
                highestPrioTask.execute();
            }
        }
    }

    public void start() {
        isRunning = true;
        automaticExecutor.start();
    }

    public void stop() {
        isRunning = false;
    }
}
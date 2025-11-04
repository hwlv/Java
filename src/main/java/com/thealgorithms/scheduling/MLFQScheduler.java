package com.thealgorithms.scheduling;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/**
 *
 * The Multi-Level Feedback Queue (MLFQ) Scheduler class.
 * the multi-level feedback 队列 (mlfq) scheduler 类.
 * This class simulates scheduling using multiple queues, where processes move
 * this 类 simulates scheduling using multiple queues, where processes move
 * between queues depending on their CPU burst behavior.
 */
public class MLFQScheduler {
    private List<Queue<Process>> queues; // Multi-level feedback queues
    private int[] timeQuantum; // Time quantum for each queue level / time quantum for each 队列 level
    private int currentTime; // Current time in the system

    /**
 *
 * Constructor to initialize the MLFQ scheduler with the specified number of
 * constructor to 初始化 the mlfq scheduler with the specified number of
 * levels and their corresponding time quantums.
 *
 * @param levels       Number of queues (priority levels)
 * @param timeQuantums Time quantum for each queue level
 * @param timequantums time quantum for each 队列 level
 */
    public MLFQScheduler(int levels, int[] timeQuantums) {
        queues = new ArrayList<>(levels);
        for (int i = 0; i < levels; i++) {
            queues.add(new LinkedList<>());
        }
        timeQuantum = timeQuantums;
        currentTime = 0;
    }

    /**
 *
 * Adds a new process to the highest priority queue (queue 0).
 * adds a new process to the highest priority 队列 (队列 0).
 *
 * @param p The process to be added to the scheduler
 */
    public void addProcess(Process p) {
        queues.get(0).add(p);
    }

    /**
 *
 * Executes the scheduling process by running the processes in all queues,
 * promoting or demoting them based on their completion status and behavior.
 * The process continues until all queues are empty.
 * the process continues until all queues are 空的.
 */
    public void run() {
        while (!allQueuesEmpty()) {
            for (int i = 0; i < queues.size(); i++) {
                Queue<Process> queue = queues.get(i);
                if (!queue.isEmpty()) {
                    Process p = queue.poll();
                    int quantum = timeQuantum[i];

                    // Execute the process for the minimum of the time quantum or the remaining time / execute the process for the 最小值 of the time quantum or the remaining time
                    int timeSlice = Math.min(quantum, p.remainingTime);
                    p.execute(timeSlice);
                    currentTime += timeSlice; // Update the system's current time / 更新 the system's current time

                    if (p.isFinished()) {
                        System.out.println("Process " + p.pid + " finished at time " + currentTime);
                    } else {
                        if (i < queues.size() - 1) {
                            p.priority++; // Demote the process to the next lower priority queue / demote the process to the next lower priority 队列
                            queues.get(i + 1).add(p); // Add to the next queue level / 添加 to the next 队列 level
                        } else {
                            queue.add(p); // Stay in the same queue if it's the last level / stay in the same 队列 if it's the last level
                        }
                    }
                }
            }
        }
    }

    /**
 *
 * Helper function to check if all the queues are empty (i.e., no process is
 * 辅助 函数 to 检查 if all the queues are 空的 (i.e., no process is
 * left to execute).
 *
 * @return true if all queues are empty, otherwise false
 * @返回 true if all queues are 空的, otherwise false
 */
    private boolean allQueuesEmpty() {
        for (Queue<Process> queue : queues) {
            if (!queue.isEmpty()) {
                return false;
            }
        }
        return true;
    }

    /**
 *
 * Retrieves the current time of the scheduler, which reflects the total time
 * elapsed during the execution of all processes.
 *
 * @return The current time in the system
 * @返回 the current time in the system
 */
    public int getCurrentTime() {
        return currentTime;
    }
}

/**
 *
 * Represents a process in the Multi-Level Feedback Queue (MLFQ) scheduling
 * represents a process in the multi-level feedback 队列 (mlfq) scheduling
 * algorithm.
 * 算法.
 */
class Process {
    int pid;
    int burstTime;
    int remainingTime;
    int arrivalTime;
    int priority;

    /**
 *
 * Constructor to initialize a new process.
 * constructor to 初始化 a new process.
 *
 * @param pid         Process ID
 * @param burstTime   CPU Burst Time (time required for the process)
 * @param arrivalTime Arrival time of the process
 */
    Process(int pid, int burstTime, int arrivalTime) {
        this.pid = pid;
        this.burstTime = burstTime;
        this.remainingTime = burstTime;
        this.arrivalTime = arrivalTime;
        this.priority = 0;
    }

    /**
 *
 *
 *
 * Executes the process for a given time slice.
 *
 * @param timeSlice The amount of time the process is executed
 */
    public void execute(int timeSlice) {
        remainingTime -= timeSlice;
        if (remainingTime < 0) {
            remainingTime = 0;
        }
    }

    /**
 *
 * Checks if the process has finished execution.
 *
 * @return true if the process is finished, otherwise false
 * @返回 true if the process is finished, otherwise false
 */
    public boolean isFinished() {
        return remainingTime == 0;
    }
}

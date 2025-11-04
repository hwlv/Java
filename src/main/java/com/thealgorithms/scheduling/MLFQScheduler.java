package com.thealgorithms.scheduling;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/**
 * The Multi-Level Feedback Queue (MLFQ) Scheduler class.
  * The Multi-Level Feedback Queue (MLFQ) Scheduler 类.
 * This class simulates scheduling using multiple queues, where processes move
  * This 类 simulates scheduling using multiple 队列s, where 处理es move
 * between queues depending on their CPU burst behavior.
  * between 队列s depending on their CPU burst behavior.
 */
public class MLFQScheduler {
    private List<Queue<Process>> queues; // Multi-level feedback queues // Multi-level feedback 队列s
    private int[] timeQuantum; // Time quantum for each queue level // Time quantum for each 队列 level
    private int currentTime; // Current time in the system // 翻译：Current time in the system

    /**
     * Constructor to initialize the MLFQ scheduler with the specified number of
      * Constructor to 初始化 the MLFQ scheduler with the specified number of
     * levels and their corresponding time quantums.
      * 翻译：levels and their corresponding time quantums.
     *
     * @param levels       Number of queues (priority levels)
     * @param timeQuantums Time quantum for each queue level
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
     * Adds a new process to the highest priority queue (queue 0).
      * Adds a new 处理 to the highest priority 队列 (队列 0).
     *
     * @param p The process to be added to the scheduler
     */
    public void addProcess(Process p) {
        queues.get(0).add(p);
    }

    /**
     * Executes the scheduling process by running the processes in all queues,
      * Executes the scheduling 处理 by running the 处理es in all 队列s,
     * promoting or demoting them based on their completion status and behavior.
      * 翻译：promoting or demoting them based on their completion status and behavior.
     * The process continues until all queues are empty.
      * The 处理 continues until all 队列s are empty.
     */
    public void run() {
        while (!allQueuesEmpty()) {
            for (int i = 0; i < queues.size(); i++) {
                Queue<Process> queue = queues.get(i);
                if (!queue.isEmpty()) {
                    Process p = queue.poll();
                    int quantum = timeQuantum[i];

                    // Execute the process for the minimum of the time quantum or the remaining time
                    int timeSlice = Math.min(quantum, p.remainingTime);
                    p.execute(timeSlice);
                    currentTime += timeSlice; // Update the system's current time // 翻译：Update the system's current time

                    if (p.isFinished()) {
                        System.out.println("Process " + p.pid + " finished at time " + currentTime);
                    } else {
                        if (i < queues.size() - 1) {
                            p.priority++; // Demote the process to the next lower priority queue // Demote the 处理 to the next lower priority 队列
                            queues.get(i + 1).add(p); // Add to the next queue level // Add to the next 队列 level
                        } else {
                            queue.add(p); // Stay in the same queue if it's the last level // Stay in the same 队列 if it's the last level
                        }
                    }
                }
            }
        }
    }

    /**
     * Helper function to check if all the queues are empty (i.e., no process is
      * Helper 函数 to check if all the 队列s are empty (i.e., no 处理 is
     * left to execute).
      * 翻译：left to execute).
     *
     * @return true if all queues are empty, otherwise false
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
     * Retrieves the current time of the scheduler, which reflects the total time
      * 翻译：Retrieves the current time of the scheduler, which reflects the total time
     * elapsed during the execution of all processes.
      * elapsed during the execution of all 处理es.
     *
     * @return The current time in the system
     */
    public int getCurrentTime() {
        return currentTime;
    }
}

/**
 * Represents a process in the Multi-Level Feedback Queue (MLFQ) scheduling
  * Represents a 处理 in the Multi-Level Feedback Queue (MLFQ) scheduling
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
     * Constructor to initialize a new process.
      * Constructor to 初始化 a new 处理.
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
     * Executes the process for a given time slice.
      * Executes the 处理 for a given time slice.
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
     * Checks if the process has finished execution.
      * Checks if the 处理 has finished execution.
     *
     * @return true if the process is finished, otherwise false
     */
    public boolean isFinished() {
        return remainingTime == 0;
    }
}

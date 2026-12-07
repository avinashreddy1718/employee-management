package org.example;

public class ThreadPriorityDemo {

    public static void main(String[] args) {

        Thread t1 = new Thread(() -> {
            System.out.println("Employee task - Thread 1");
        });

        Thread t2 = new Thread(() -> {
            System.out.println("Salary report - Thread 2");
        });

        Thread t3 = new Thread(() -> {
            System.out.println("Department task - Thread 3");
        });

        // Set thread priorities
        t1.setPriority(Thread.MIN_PRIORITY);
        t2.setPriority(Thread.NORM_PRIORITY);
        t3.setPriority(Thread.MAX_PRIORITY);

        // Start threads
        t1.start();
        t2.start();
        t3.start();
    }
}
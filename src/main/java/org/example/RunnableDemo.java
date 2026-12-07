package org.example;

public class RunnableDemo {

    public static void main(String[] args) {

        Runnable task1 = () -> {
            System.out.println("Fetching employee records...");
        };

        Runnable task2 = () -> {
            System.out.println("Generating salary report...");
        };

        Thread t1 = new Thread(task1);
        Thread t2 = new Thread(task2);

        t1.start();
        t2.start();
    }
}
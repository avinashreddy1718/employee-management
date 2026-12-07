package org.example;

public class ThreadJoinDemo {

    public static void main(String[] args) {

        Thread t1 = new Thread(() -> {
            System.out.println("Fetching employee records...");
        });

        Thread t2 = new Thread(() -> {
            System.out.println("Generating salary report...");
        });

        t1.start();

        try {
            t1.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        t2.start();
    }
}
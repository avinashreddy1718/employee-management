package org.example;

public class ThreadLifecycleDemo {

    public static void main(String[] args)
            throws InterruptedException {

        Thread t1 = new Thread(() -> {

            try {
                System.out.println("Thread is running...");

                Thread.sleep(2000);

                System.out.println("Thread work completed.");

            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });

        // State 1: NEW
        System.out.println("Before start: " + t1.getState());

        t1.start();

        // State 2: RUNNABLE
        System.out.println("After start: " + t1.getState());

        // State 3: TIMED_WAITING
        Thread.sleep(500);
        System.out.println("During sleep: " + t1.getState());

        // Wait until thread finishes
        t1.join();

        // State 4: TERMINATED
        System.out.println("After completion: " + t1.getState());
    }
}
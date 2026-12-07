    package org.example;

    public class MultithreadingDemo {

        public static void main(String[] args) {

            Thread t1 = new Thread(() -> {
                System.out.println("Fetching employees...");
            });

            Thread t2 = new Thread(() -> {
                System.out.println("Generating salary report...");
            });

            t1.start();
            t2.start();
        }
    }
package org.example;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ExecutorServiceDemo {

    public static void main(String[] args) {

        ExecutorService executor =
                Executors.newFixedThreadPool(2);

        executor.submit(() ->
                System.out.println("Fetching employee records...")
        );

        executor.submit(() ->
                System.out.println("Generating salary report...")
        );

        executor.submit(() ->
                System.out.println("Processing department data...")
        );

        executor.shutdown();
    }
}
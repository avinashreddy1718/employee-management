package org.example;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class CallableFutureDemo {

    public static void main(String[] args) throws Exception {

        ExecutorService executor =
                Executors.newSingleThreadExecutor();

        Callable<Integer> task = () -> {
            System.out.println("Calculating employee bonus...");

            Thread.sleep(2000);

            return 5000;
        };

        Future<Integer> result = executor.submit(task);

        System.out.println("Task submitted.");

        Integer bonus = result.get();

        System.out.println("Employee bonus: " + bonus);

        executor.shutdown();
    }
}
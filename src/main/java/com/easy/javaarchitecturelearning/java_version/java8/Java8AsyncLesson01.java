package com.easy.javaarchitecturelearning.java_version.java8;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Java asynchronous programming with CompletableFuture:
 *      Supports non-blocking callbacks: thenAccept / whenComplete
 *      Supports sequential / parallel / aggregated orchestration
 *      Provides exception handling methods such as exceptionally / handle
 *      Supports passing a custom thread pool tailored to business scenarios
 *
 *
 * */
public class Java8AsyncLesson01 {

    // Custom thread pool (recommended in production; tune core parameters based on workload)
    private static final ExecutorService CUSTOM_POOL = Executors.newFixedThreadPool(5);


    public static void main(String[] args) {


        /***
         * Case where no return value is needed
         *
         * */
        CompletableFuture<Void> completableFuture = CompletableFuture.runAsync(() -> {
            System.out.println("无返回值的情况： thread size name >>>>  : " + Thread.currentThread().getName());
        }, CUSTOM_POOL);

        completableFuture.join();
        CUSTOM_POOL.shutdown();

    }
}

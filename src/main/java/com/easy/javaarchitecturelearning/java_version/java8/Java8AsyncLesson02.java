package com.easy.javaarchitecturelearning.java_version.java8;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Java8AsyncLesson02 {

    private static final ExecutorService customized_pool  = Executors.newFixedThreadPool(5);

    public static void main(String[] args) {

        CompletableFuture<Integer> future = CompletableFuture.supplyAsync( () -> {
            System.out.println("带返回值 ------ >>>>>>>>> "+ Thread.currentThread().getName());

            try {
                Thread.sleep(100);

            }catch (InterruptedException ex){

            }
            return 9999; // Return count

        }, customized_pool);


//        future.thenAcceptAsync(result  -> {
//            System.out.println("Async task result: "+ result);
//        });

        future.thenAccept( result -> {
            System.out.println("result value: " + result);
        });
        future.join();
        customized_pool.shutdown();
    }
}

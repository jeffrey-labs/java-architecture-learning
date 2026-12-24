package com.easy.javaarchitecturelearning.interview.thread;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * ThreadPoolLesson:
 *  corePoolSize: number of core threads in the thread pool
 *  maximumPoolSize: maximum number of threads allowed in the thread pool
 *  keepAliveTime: maximum idle time for excess threads when active threads exceed corePoolSize
 *  unit: time unit for keepAliveTime
 *  workQueue: queue used to hold pending tasks
 *  handler: rejection policy for tasks exceeding thread capacity and queue size
 * */
public class ThreadPoolLesson {



    public static void main(String[] args) {

        ExecutorService executorService01 = Executors.newSingleThreadExecutor();
        ExecutorService executorService02 = Executors.newCachedThreadPool();
        ExecutorService executorService03 =  Executors.newFixedThreadPool(10);
        ExecutorService executorService04 = Executors.newScheduledThreadPool(5);

        Runnable customized_runnable  =  new Runnable() {
            @Override
            public void run() {
                System.out.println("this is customized_runnable >>>>> ");
            }
        };



        System.out.println("executorService01 method value: >>>" + executorService01);
        // Approach 2
        executorService01.execute(customized_runnable);
        // Approach 1
//        executorService01.submit(customized_runnable);
        executorService01.shutdown();

    }
}

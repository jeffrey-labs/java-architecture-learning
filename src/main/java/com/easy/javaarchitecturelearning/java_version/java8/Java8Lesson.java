package com.easy.javaarchitecturelearning.java_version.java8;

import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

/***
 * Java Thread:
 *      run: regular method call, executes synchronously without creating a new thread, can be called repeatedly
 *      start: starts a new thread; JVM transitions it from NEW to RUNNABLE via native call, executes asynchronously, can only be called once
 *
 *      Implement the Runnable interface
 *      Extend the Thread class
 *
 *      Thread states:
 *          NEW, RUNNABLE, BLOCKED, WAITING, TIMED_WAITING, TERMINATED
 *
 * Thread pool: ThreadPool
 *
 *
 * */

public class Java8Lesson {

    public static void main(String[] args) throws ExecutionException, InterruptedException {

        Runnable runnable  = new Runnable() {
            @Override
            public void run() {
                System.out.println("旧版本的内部类");
            }
        };

        Java8Lesson java8Lesson  = new Java8Lesson();
        Java8Test java8Test  = new Java8Test();
        Thread process_thread = new Thread(runnable,"test runnable -----------");
        System.out.println(process_thread.getState());
        process_thread.start(); // Calling twice throws IllegalThreadStateException
        System.out.println("start state ->>>>>" + process_thread.getState());
        process_thread.run();
        System.out.println("run state ->>>>>" + process_thread.getState());

        System.out.println(">>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>");

        // Create a fixed-size thread pool (ThreadPoolExecutor)
        ExecutorService pool  = Executors.newFixedThreadPool(2);
        pool.execute(() -> System.out.println("线程池执行runnable: " + Thread.currentThread().getName()));

        Future<Integer> future = pool.submit( () ->{
            Thread.sleep(10);
            return 100;
        });

        System.out.println("callable result >>>>>>>:  " + future.get());
        pool.shutdown();


        AtomicInteger i  = new AtomicInteger();
        ScheduledExecutorService schedulPool = Executors.newScheduledThreadPool(1);
        schedulPool.scheduleAtFixedRate(() -> {
            System.out.println("test scheduleAtFixedRate count: " +  i.getAndIncrement());
        }, 1, 100, TimeUnit.SECONDS); // Previous start time + fixed period; catches up on missed executions



        ScheduledExecutorService customizedPools = Executors.newScheduledThreadPool(1);
        customizedPools.scheduleWithFixedDelay(() -> {
            System.out.println("test scheduleWithFixedDelay count: " +  i.getAndIncrement());
        }, 1, 100, TimeUnit.SECONDS); // Previous completion time + fixed delay; no catch-up

    }

}
class Java8Test{

    public static final String str  = """
            Java8 Lamdba表达式 函数式编程基础 可传递的代码块 
            lamdba好处：
                减少代码量，简化逻辑，高效
            """;

    public void test(){
        Runnable runnable  = new Runnable() {
            @Override
            public void run() {
                System.out.println("旧版本的内部类");
            }
        };

        // Java 8: implement Runnable using a lambda expression
        Runnable newrunnable  = ()-> System.out.println("Lambda简化写法");
    }
}




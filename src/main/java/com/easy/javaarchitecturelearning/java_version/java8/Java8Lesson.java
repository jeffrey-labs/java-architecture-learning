package com.easy.javaarchitecturelearning.java_version.java8;

import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

/***
 * Java 线程 Thread：
 *      run： 普通方法调用，同步执行任务 无新线程 可以重复调用
 *      start ：启动一个新线程，JVM通过native从新建状态转换就绪状态 异步执行 限制调用一次
 *
 *      实现runnable接口
 *      继承 thread类型
 *
 *      线程状态：
 *          NEW， RUNNABLE，BLOCKED，WAITING，TIMED_WAITING，TERMINATED
 *
 * 线程池：ThreadPool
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
        process_thread.start(); //调用两次 抛IllegalThreadStateException
        System.out.println("start state ->>>>>" + process_thread.getState());
        process_thread.run();
        System.out.println("run state ->>>>>" + process_thread.getState());

        System.out.println(">>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>");

        //创建固定线程数的线程池。ThreadPoolExecutor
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
        }, 1, 100, TimeUnit.SECONDS); //上一次执行的开始时间+固定频率 有追赶的任务



        ScheduledExecutorService customizedPools = Executors.newScheduledThreadPool(1);
        customizedPools.scheduleWithFixedDelay(() -> {
            System.out.println("test scheduleWithFixedDelay count: " +  i.getAndIncrement());
        }, 1, 100, TimeUnit.SECONDS); //上一次任务的结束时间+ 固定的执行 无追赶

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

        // Java8：Lambda表达式实现Runnable
        Runnable newrunnable  = ()-> System.out.println("Lambda简化写法");
    }
}




package com.easy.javaarchitecturelearning.interview.thread;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * ThreadPoolLesson:
 *  corePoolSize:线程池核心线程数量
 *  maximumPoolSize:线程池最大线程数量
 *  keepAliverTime:当活跃线程数大于核心线程数时，空闲的多余线程最大存活时间
 *  unit:存活时间的单位
 *  workQueue:存放任务的队列
 *  handler:超出线程范围和队列容量的任务的处理程序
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
        //方式二
        executorService01.execute(customized_runnable);
        //方式一
//        executorService01.submit(customized_runnable);
        executorService01.shutdown();

    }
}

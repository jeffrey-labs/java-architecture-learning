package com.easy.javaarchitecturelearning.java_version.java8;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Java 异步编程 ComplateableFuture：
 *      支持非阻塞回调 ： thenAccept/whenComplete
 *      支持串行 / 并行 / 聚合编排
 *      提供exceptionally/handle等异常处理方法
 *      支持传入自定义线程池，适配业务场景
 *
 *
 * */
public class Java8AsyncLesson01 {

    // 自定义线程池（实战推荐，核心参数根据业务调整）
    private static final ExecutorService CUSTOM_POOL = Executors.newFixedThreadPool(5);


    public static void main(String[] args) {


        /***
         * 无需返回结果的情况
         *
         * */
        CompletableFuture<Void> completableFuture = CompletableFuture.runAsync(() -> {
            System.out.println("无返回值的情况： thread size name >>>>  : " + Thread.currentThread().getName());
        }, CUSTOM_POOL);

        completableFuture.join();
        CUSTOM_POOL.shutdown();

    }
}

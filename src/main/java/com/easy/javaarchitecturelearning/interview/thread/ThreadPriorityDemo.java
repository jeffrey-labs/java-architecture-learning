package com.easy.javaarchitecturelearning.interview.thread;
/**
 * Java线程优先级：
 *  Java 线程支持设置优先级，范围为 1~10，默认优先级是 5（主线程），子线程继承父线程优先级
 *  Java默认优先级5是主线程
 *
 * */
public class ThreadPriorityDemo {
    public static void main(String[] args) {
        // 1. 查看主线程默认优先级
        System.out.println("主线程默认优先级：" + Thread.currentThread().getPriority()); // 输出 5

        // 2. 创建3个不同优先级的线程
        Thread threadA = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                System.out.println(Thread.currentThread().getName() + " 执行，优先级：" + Thread.currentThread().getPriority());
                try {
                    Thread.sleep(100); // 短暂休眠，让调度效果更明显
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }, "线程A（低优先级）");

        Thread threadB = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                System.out.println(Thread.currentThread().getName() + " 执行，优先级：" + Thread.currentThread().getPriority());
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }, "线程B（默认优先级）");

        Thread threadC = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                System.out.println(Thread.currentThread().getName() + " 执行，优先级：" + Thread.currentThread().getPriority());
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }, "线程C（高优先级）");

        // 3. 设置优先级
        threadA.setPriority(Thread.MIN_PRIORITY); // 1
        threadB.setPriority(Thread.NORM_PRIORITY); // 5（默认，可不设置）
        threadC.setPriority(Thread.MAX_PRIORITY); // 10

        // 4. 启动线程
        threadA.start();
        threadB.start();
        threadC.start();
    }
}
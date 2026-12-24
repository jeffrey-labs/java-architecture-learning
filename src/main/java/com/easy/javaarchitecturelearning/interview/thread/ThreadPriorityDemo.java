package com.easy.javaarchitecturelearning.interview.thread;
/**
 * Java Thread Priority:
 *  Java threads support priority levels from 1 to 10; the default priority is 5 (main thread), and child threads inherit their parent's priority
 *  Java's default priority of 5 is used by the main thread
 *
 * */
public class ThreadPriorityDemo {
    public static void main(String[] args) {
        // 1. Check the main thread's default priority
        System.out.println("主线程默认优先级：" + Thread.currentThread().getPriority()); // Outputs 5

        // 2. Create 3 threads with different priorities
        Thread threadA = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                System.out.println(Thread.currentThread().getName() + " 执行，优先级：" + Thread.currentThread().getPriority());
                try {
                    Thread.sleep(100); // Short sleep to make scheduling differences more visible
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

        // 3. Set thread priorities
        threadA.setPriority(Thread.MIN_PRIORITY); // 1
        threadB.setPriority(Thread.NORM_PRIORITY); // 5 (default, optional)
        threadC.setPriority(Thread.MAX_PRIORITY); // 10

        // 4. Start threads
        threadA.start();
        threadB.start();
        threadC.start();
    }
}
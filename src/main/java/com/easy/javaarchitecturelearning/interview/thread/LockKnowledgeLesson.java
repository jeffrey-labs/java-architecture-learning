package com.easy.javaarchitecturelearning.interview.thread;
/**
 * Lock Knowledge:
 *
 *
 * */
public class LockKnowledgeLesson {
    // synchronized on an instance method locks on the current instance (this)
    public synchronized void instanceSyncMethod() {
        // Synchronized logic, e.g., operating on instance variables
        System.out.println("实例同步方法，当前线程：" + Thread.currentThread().getName());
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    // synchronized on a static method locks on the class object (LockKnowledgeLesson.class)
    public static synchronized void staticSyncMethod() {
        System.out.println("静态同步方法，当前线程：" + Thread.currentThread().getName());
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }


    public static void main(String[] args) {
        LockKnowledgeLesson demo1 = new LockKnowledgeLesson();
        LockKnowledgeLesson demo2 = new LockKnowledgeLesson();

        // Thread 1 executes demo1's synchronized instance method
        new Thread(() -> demo1.instanceSyncMethod(), "线程1").start();
        // Thread 2 executes demo2's synchronized instance method (independent of demo1's lock, can run concurrently)
        new Thread(() -> demo2.instanceSyncMethod(), "线程2").start();

        System.out.println(">>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>");

        // Both threads execute the same static synchronized method, running serially (sharing the class lock)
        new Thread(LockKnowledgeLesson::staticSyncMethod, "线程101").start();
        new Thread(LockKnowledgeLesson::staticSyncMethod, "线程202").start();
    }
}
/**
 * Conditions for deadlock in Java:
 *   1. Mutual exclusion
 *   2. Hold and wait
 *   3. No preemption
 *   4. Circular wait
 *
 * */

package com.easy.javaarchitecturelearning.interview.thread;
/**
 * Lock Knowledge：
 *
 *
 * */
public class LockKnowledgeLesson {
    // synchronized修饰实例方法，锁是当前SyncDemo的实例（this）
    public synchronized void instanceSyncMethod() {
        // 同步代码逻辑：比如操作实例变量
        System.out.println("实例同步方法，当前线程：" + Thread.currentThread().getName());
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    // synchronized修饰静态方法，锁是SyncDemo.class（类锁）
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

        // 线程1执行demo1的实例同步方法
        new Thread(() -> demo1.instanceSyncMethod(), "线程1").start();
        // 线程2执行demo2的实例同步方法（和demo1的锁无关，可同时执行）
        new Thread(() -> demo2.instanceSyncMethod(), "线程2").start();

        System.out.println(">>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>");

        // 两个线程执行同一个静态同步方法，会串行执行（共享类锁）
        new Thread(LockKnowledgeLesson::staticSyncMethod, "线程101").start();
        new Thread(LockKnowledgeLesson::staticSyncMethod, "线程202").start();
    }
}
/**
 * Java死锁条件：
 *   1.互斥
 *   2.持有并等待
 *   3.不可剥夺
 *   4.循环等待
 *
 * */

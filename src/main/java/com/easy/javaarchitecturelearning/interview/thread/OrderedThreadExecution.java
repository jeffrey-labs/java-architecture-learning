package com.easy.javaarchitecturelearning.interview.thread;

public class OrderedThreadExecution {
    // 共享锁对象（所有线程必须使用同一个锁，才能协作）
    private static final Object lock = new Object();
    // 当前该执行的线程标识（初始为A，先执行A线程）
    private static String currentFlag = "A";

    public static void main(String[] args) {
        // 线程A：执行完后将标识改为B
        Thread threadA = new Thread(() -> {
            synchronized (lock) {
                // 循环检查：防止虚假唤醒导致顺序错乱（必须用while，不能用if）
                while (!"A".equals(currentFlag)) {
                    try {
                        lock.wait(); // 不是自己的执行时机，等待
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                }
                // 执行A任务
                System.out.println("线程A执行任务");
                // 更新标识为B，唤醒等待的线程
                currentFlag = "B";
                lock.notifyAll();
            }
        }, "Thread-A");

        // 线程B：执行完后将标识改为C
        Thread threadB = new Thread(() -> {
            synchronized (lock) {
                while (!"B".equals(currentFlag)) {
                    try {
                        lock.wait();
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                }
                // 执行B任务
                System.out.println("线程B执行任务");
                // 更新标识为C，唤醒等待的线程
                currentFlag = "C";
                lock.notifyAll();
            }
        }, "Thread-B");

        // 线程C：执行完后标识可置空（无后续线程）
        Thread threadC = new Thread(() -> {
            synchronized (lock) {
                while (!"C".equals(currentFlag)) {
                    try {
                        lock.wait();
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                }
                // 执行C任务
                System.out.println("线程C执行任务");
                // 唤醒剩余等待线程（可选，因为无后续线程）
                lock.notifyAll();
            }
        }, "Thread-C");

        // 启动线程（启动顺序不影响执行顺序，因为有标识控制）
        threadC.start();
        threadB.start();
        threadA.start();
    }
}
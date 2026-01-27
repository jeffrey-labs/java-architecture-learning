package com.easy.javaarchitecturelearning.interview.thread;

/***
 *  Java：
 *      wait notify，notifyAll区别:
 *          对象级别的锁：wait，notifgy，notifyall
 *          wait & nitify 同步块中使用
 *
 * 什么是线程安全？
 *      1.不可变 2.绝对线程安全 3.相对线程安全 4，线程非安全
 *
 * Synchronized vs ReentrantLock区别：
 *      Synchronized：代码块 JVM实现
 *      ReentrantLock lock和unlick 配合 try catch finally完成
 *
 *
 *
 * */
public class ThreadPriorityLesson {


    public static void main(String[] args) {
        System.out.println("this is question");
    }
}

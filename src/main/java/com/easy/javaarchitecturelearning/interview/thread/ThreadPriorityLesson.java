package com.easy.javaarchitecturelearning.interview.thread;

/***
 *  Java:
 *      Differences between wait, notify, and notifyAll:
 *          Object-level locks: wait, notify, notifyAll
 *          wait & notify must be used inside a synchronized block
 *
 * What is thread safety?
 *      1. Immutable 2. Absolutely thread-safe 3. Relatively thread-safe 4. Not thread-safe
 *
 * Differences between synchronized and ReentrantLock:
 *      synchronized: code block / method, implemented by the JVM
 *      ReentrantLock: lock and unlock used together with try-catch-finally
 *
 *
 *
 * */
public class ThreadPriorityLesson {


    public static void main(String[] args) {
        System.out.println("this is question");
    }
}

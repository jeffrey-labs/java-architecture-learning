package com.easy.javaarchitecturelearning.interview.thread;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadPoolExecutor;

/***
 * Java Knowledge API
 *  Extend the Thread class
 *  Implement the Runnable interface
 *  Implement the Callable interface
 *  Create threads via a thread pool
 *
 * */
public class ThreadLesson02 {
    public static void main(String[] args) throws Exception {

        Thread01 thread01  =  new Thread01();
        thread01.run();
        thread01.start();
        System.out.println("thread01 name: >>>>>>>>>>" + thread01.getName() + " \n" + "thread01 state : "+ thread01.getState());
        System.out.println(">>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>");
        Thread01 thread01_01 = new Thread01();
        System.out.println("thread01_01 name: >>>>>>>>>>" + thread01_01.getName() + " \n" + "thread01_01 state : "+ thread01_01.getState());
        thread01_01.start();
        System.out.println("thread01_01 name: >>>>>>>>>>" + thread01_01.getName() + " \n" + "thread01_01 state : "+ thread01_01.getState());
        Thread02 thread02 = new Thread02();
        thread02.run();

        Thread03 thread03 = new Thread03();
        thread03.call();
    }
}

class Thread01 extends Thread{

    @Override
    public void run(){
        System.out.println("Thread01 extends Thread method run>>>>>>>");
    }

    @Override
    public void start(){
        System.out.println("Thread01 extends Thread method start>>>>>>>");
    }
}

class Thread02 implements Runnable{

    /**
     * Runs this operation.
     */
    @Override
    public void run() {
        System.out.println("Thread02 implement runnable method >>>>>>>");
    }

}

class Thread03 implements Callable{

    /**
     * Computes a result, or throws an exception if unable to do so.
     *
     * @return computed result
     * @throws Exception if unable to compute a result
     */
    @Override
    public Object call() throws Exception {
        System.out.println("Thread03 Callable method >>>>>>>");
        return null;
    }
}

class Thread04{

    ExecutorService customizedExecutorService  = Executors.newFixedThreadPool(3);




}


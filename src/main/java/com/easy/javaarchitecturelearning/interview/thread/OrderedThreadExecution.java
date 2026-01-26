package com.easy.javaarchitecturelearning.interview.thread;

public class OrderedThreadExecution {

    public static  final  Object lock  = new Object();
    public  static    String currentFlag = "A";

    public static void main(String[] args) {


        Thread threadA  = new Thread(() -> {
            synchronized (lock){
                while (!"A".equals(currentFlag) ){
                    try{
                        lock.wait();
                    }catch (InterruptedException ex){
                        Thread.currentThread().interrupt();
                        return;
                    }
                }

                System.out.println("线程A已执行");
                currentFlag = "B";

                lock.notifyAll();
            }


        },"Thread-A");

        Thread  threadB  = new Thread(()->{
            synchronized (lock){
                while (!"B".equals(currentFlag)){
                    try{
                        lock.wait();
                    }catch (InterruptedException ex){
                        Thread.currentThread().interrupt();
                        return;
                    }
                }

                System.out.println("线程B已执行");
                currentFlag = "C";
                lock.notifyAll();

            }
        },"Thread-B");

        Thread threadC  = new Thread(()->{
            synchronized (lock){
                while (!"C".equals(currentFlag)){
                    try{
                        lock.wait();
                    }catch (InterruptedException ex){
                        return;
                    }
                }

                System.out.println("线程C已执行");
                lock.notifyAll();
            }
        },"Thread-C");

        threadA.start();
        threadB.start();
        threadC.start();


    }
}
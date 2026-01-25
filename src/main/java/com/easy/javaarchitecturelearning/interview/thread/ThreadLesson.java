package com.easy.javaarchitecturelearning.interview.thread;

public class ThreadLesson {
    public static void main(String[] args) {
        Thread thread  = new Thread();
        TestThread02 testThread02 = new TestThread02();
        testThread02.run();

        TestThread01 testThread01 = new TestThread01();
        System.out.println("testThread01 thread getName : " + testThread01.getName() + " \n" + "testThread01 thread getState value: " + testThread01.getState());
        testThread01.run();

        System.out.println(">>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>");

        System.out.println("testThread01 thread getName : " + testThread01.getName() + " \n" + "testThread01 thread getState value: " + testThread01.getState());
        testThread01.start();

        testThread01.interrupt();
        testThread01.isAlive();
        testThread01.getPriority();
        System.out.println(">>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>");

        System.out.println("testThread01 thread getName : " + testThread01.getName() + " \n" + "testThread01 thread getState value: " + testThread01.getState());

        System.out.println(">>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>");
        TestThread02 thread02  = new TestThread02();
        System.out.println("thread02 thread getState value: " + thread02);

    }
}

class TestThread01 extends Thread{

    Runnable customized = new Runnable() {
        @Override
        public void run() {
            System.out.println("extends Thread implement functio ");
        }
    };

    Thread customizedThread =  new Thread(customized, "TestThread01 Thread function");

}



class TestThread02 implements Runnable{

    @Override
    public void run() {
        System.out.println("overwrite run() method implement runnable function");
    }

    public void start(){
        System.out.println("overwrite start() method implement runnable function");
    }
}

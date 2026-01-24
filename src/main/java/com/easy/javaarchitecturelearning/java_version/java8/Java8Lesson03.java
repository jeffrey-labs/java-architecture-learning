package com.easy.javaarchitecturelearning.java_version.java8;

/**
 * 20260124 Java Thread Knowledge
 *
 * CompletableFuture VS Future：
 *
 *
 * */
public class Java8Lesson03 {
    public static void main(String[] args) {

        Runnable customized_runnable  = new Runnable() {
            @Override
            public void run() {
                System.out.println("learning runnable >>>>>");
            }
        };

        Thread thread  = new Thread(customized_runnable, "test");
        System.out.println("Java8Lesson03 Thread state: >>>> " + thread.getState());
        thread.run();
        System.out.println("Java8Lesson03 Thread state: >>>> " + thread.getState());
        thread.start();
        System.out.println("Java8Lesson03 Thread state: >>>> " + thread.getState());

    }
}

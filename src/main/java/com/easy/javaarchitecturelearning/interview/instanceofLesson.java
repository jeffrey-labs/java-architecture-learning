package com.easy.javaarchitecturelearning.interview;

import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/**
 * instanceof Knowledge:
 *
 *
 * */
public class instanceofLesson {
    public static void main(String[] args) {

//        boolean result  = obj instanceof  Class;
        int i =0;
//        System.out.println(i instanceof Integer);
//        Integer result  = new Integer(1);
//        System.out.println(result instanceof  Object);

        String str  = new String("str value");// Strong reference
        System.out.println(str);

        WeakReference<String> weakReference = new WeakReference<>("weakreference test");
        System.out.println(weakReference);

        PhantomReference<String> phantomReference = new PhantomReference<>("PhantomReference test", new ReferenceQueue<>());
        System.out.println(phantomReference);
    }
}

package com.easy.javaarchitecturelearning.interview;

public class JavaBasicKnowledge {
    public static void main(String[] args) {

        /**
         * JavaBasicKnowledge:
         *
         * */

        short a1 = 10000;// 2 bytes, 16-bit, 65535 (-128 ~ 127)
        short a1_1 = Byte.MAX_VALUE; //
        int a2 = 1000;
        int a2_2 = Integer.MIN_VALUE; // -2147483648 -  21e
        long a3 = 20000000;
        char a4 = 'a';
        byte a5 = 1;//1
        double a6 = 31.1415;
        float a7 = 3.111111f;
        boolean a8 = 1 < 0;

        System.out.println(a1 + " \n" + a2 + " \n " + a3 + " \n " + a4 + " \n " + a5 + " \n " + a6 + " \n " + a7 + " \n " + a8 + " \n ");


        System.out.println(a1_1 + "\n" + a2_2);

        JavaBasicKnowledge javaBasicKnowledge = new JavaBasicKnowledge();


        Thread thread = new Thread();

//        object.wait();
//        thread.notifyAll();


        /****
         * Overview of common Object methods:
         *
         *      clone method
         *      finalize method
         *      equals method:
         *             equals is different from ==
         *      hashCode method:
         *      notify method:
         *      notifyAll method
         *
         *
         *
         * */

        Object object = new Object();

//        User user = User.class.newInstance();

        /**
         * Create a Runnable implementation class
         * Override the run method
         * Create a Runnable instance
         * Create a Thread object
         *
         * */


    }
}

class User{

    public User(){

    }
}
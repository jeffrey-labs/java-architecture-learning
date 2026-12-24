package com.easy.javaarchitecturelearning.interview.try_catch_finally;


/***
 * Java try-catch-finally:
 *      Scenario 1: return inside the try block:
 *          Execution flow: try reaches return -> defer return, execute finally -> after finally finishes, execute the try return
 *
 *      Scenario 2: return inside the catch block:
 *          Execution flow: try throws exception -> catch reaches return -> defer return, execute finally -> after finally finishes, execute the catch return
 *
 *
 *      Scenario 3: throw inside the try block, break inside the catch block:
 *          break is deferred; finally executes first
 *
 *
 *
 *
 * */

public class JavaTryCatchFinally {
    public static void main(String[] args) {

//        testException();
//        System.out.println(getLong());
//        testNotFinallyReturn();
        testExit();
    }

    private static Long getLong(){


        long start  = System.currentTimeMillis();
        System.out.println("start >>>>>>>>" + start);
        try {
            int a  = 10 / 2;
            System.out.println("try >>>>>" +  (System.currentTimeMillis() -  start)  + " \n ");
            return start + Long.parseLong(String.valueOf(a));
        }catch (Exception ex){
            System.out.println("catch >>>>>>>"+ " \n ");
            return System.currentTimeMillis() - start;

        }finally {
            System.out.println("finally >>>>>>>>>>" + (System.currentTimeMillis() - start)+ " \n ");
            return System.currentTimeMillis() - start;
        }

    }


    private static void testException(){
        try {
            System.out.println("try块：准备抛异常 >>>>>>>>");
            int a = 1 / 0; // Throws ArithmeticException
            System.out.println("try块：已经抛异常<<<<<<<<");
            return;
        } catch (ArithmeticException e) {
            System.out.println("catch块：捕获到算术异常 <<<<<<<<<");
            return;
        } finally {
            System.out.println("finally块：必然执行"); // Always printed
//            return;
        }
//        System.out.println("Subsequent code: executes normally");
//        return;
    }


    private static void testNotFinallyReturn(){
        for (int i = 0; i < 2; i++) {
            try {
                int a = 1 / 0;
                System.out.println("try方法执行>>>>>>");
            } catch (ArithmeticException e) {
                System.out.println("catch块：准备break");
                break; // Execution deferred
            } finally {
                System.out.println("finally块：先执行我"); // Always printed
            }
        }
        System.out.println("循环外代码：执行");
    }


    private static void testExit(){
        try {
            System.out.println("try块：执行System.exit");
            System.out.println("强制终止JVM");
            System.exit(0); // Forcefully terminate the JVM
        } catch (Exception e) {
            System.out.println("catch块：不会执行");
        } finally {
            System.out.println("finally块：不会执行"); // JVM has already exited, no output
        }
    }
}

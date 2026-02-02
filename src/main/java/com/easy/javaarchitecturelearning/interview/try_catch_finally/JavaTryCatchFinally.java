package com.easy.javaarchitecturelearning.interview.try_catch_finally;


/***
 * Java try-catch-finally:
 *      场景1:try 块中有 return:
 *          执行流程：try 执行到 return → 暂缓 return，执行 finally → 执行完毕后，执行 try 的 return
 *
 *      场景2:catch 块中有 return:
 *          执行流程：try 抛异常 → catch 执行到 return → 暂缓 return，执行 finally → 执行完毕后，执行 catch 的 return
 *
 *
 *      场景3：try 块中有 throw，catch 中有 break
 *          break：暂缓执行 finally先执行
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
            int a = 1 / 0; // 抛出算术异常
            System.out.println("try块：已经抛异常<<<<<<<<");
            return;
        } catch (ArithmeticException e) {
            System.out.println("catch块：捕获到算术异常 <<<<<<<<<");
            return;
        } finally {
            System.out.println("finally块：必然执行"); // 一定会输出
//            return;
        }
//        System.out.println("程序后续代码：正常执行");
//        return;
    }


    private static void testNotFinallyReturn(){
        for (int i = 0; i < 2; i++) {
            try {
                int a = 1 / 0;
                System.out.println("try方法执行>>>>>>");
            } catch (ArithmeticException e) {
                System.out.println("catch块：准备break");
                break; // 暂缓执行
            } finally {
                System.out.println("finally块：先执行我"); // 一定会输出
            }
        }
        System.out.println("循环外代码：执行");
    }


    private static void testExit(){
        try {
            System.out.println("try块：执行System.exit");
            System.out.println("强制终止JVM");
            System.exit(0); // 强制终止JVM
        } catch (Exception e) {
            System.out.println("catch块：不会执行");
        } finally {
            System.out.println("finally块：不会执行"); // JVM已退出，无输出
        }
    }
}

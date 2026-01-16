package com.easy.javaarchitecturelearning.interview;

import java.util.Arrays;

/**
 * Java Learning
 *
 * */
public class JavaLearning {

    public static String str =  "this is desciption for java language !!!!";

    public static void main(String[] args) {

        System.out.println(str);

        /**
         * 8种基本的数据类型： short/int/long/float/double/byte/char/boolean
         * */
        int a  =  100;
        int b  =  100;
        System.out.println(a == b);

        Integer a2 =  200;
        Integer b2  = 200;

        System.out.println(a2 == b2);
        System.out.println(a2.compareTo(b2));
        System.out.println(a2.equals(b2));



        Integer a3 =  Integer.MAX_VALUE;
        Integer b3 = Integer.MIN_VALUE;
        System.out.println("a3 value: "+ a3 + " \n"+ "b3 value: " + b3);

        Long a4 = 100L;
        Long b4 = 100L;

        System.out.println(a4 == b4);
        System.out.println(a4.equals(b4));
        System.out.println(a4.compareTo(b4));
 

        /**
         * hashcode和equal比较
         *  equal相等 hashcode一定相等
         *  hashcode相等，equal不一定相等   （常数级效率 哈希定位：时间复杂度o（1））
         *  compareTo相等 equal相等 反之亦然
         *
         *  无hashcode：需要全量比对哈希桶下标 ｜ 
         *
         * */

        System.out.println(b4.hashCode());

        float a5 = 3.14f;
        float b5 = 3.14f;
        System.out.println(a5 == b5);

        Float a6 = 3.14f;
        Float b6 = 3.14f;
        System.out.println(a6.equals(b6));
        System.out.println(a6.compareTo(b6));
        System.out.println(a6.hashCode());
        System.out.println(b6.hashCode());

        /**
         * equal:比较两个对象的地址
         * hashcode：根据对象的内存地址生成哈希值-》地址相同哈希值相同
         *
         * */


        double a7 = 3.1415926;
        double b7 = 3.1415926;
        System.out.println(a7 == b7);

        Double a8 =  3.1415926;
        Double b8 =  3.1415926;
        System.out.println(a8.equals(b8));
        System.out.println(a8.compareTo(b8));

        short  a9 = 10;
        byte a10 = 100;
        char a11  = 'c';
        boolean a12 = Boolean.FALSE;
        System.out.println("short value:"+a9 +"\n"+"byte value:"+a10+"\n" + "char value:"+a11+"\n" +"boolean value:"+a12 );


        /**
         * 引用类型：string/数组/集合框架/Stringbuilder/StringBuffer
         *
         * */

        String x1 = "this is question";
        String y1 = "this is another question";
        String x2 = "this is question";
        System.out.println(x1.equals(x2));
        System.out.println(x1.compareTo(x2));
        System.out.println(x1.hashCode() == x2.hashCode());
        System.out.println(x1.equals(y1));
        String x3  = x2;
        System.out.println(x3.hashCode() == x1.hashCode());

        int [] arr =  {1,2,3,4,5,6};
        System.out.println(arr.length);

        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }


        /**
         * String不可变字符序列
         *  StringBuilder 非线程安全
         *  StringBuffer 线程安全
         *
         * */

        StringBuffer stringBuffer = new StringBuffer("12345678");

        stringBuffer.append(9);
        System.out.println(stringBuffer);

        stringBuffer.reverse();
        System.out.println(stringBuffer);

        stringBuffer.append("ceshi");
        stringBuffer.append(3.1415f);
        stringBuffer.append(false);
        System.out.println(stringBuffer);

        stringBuffer.insert(2, "ddd");
        System.out.println(stringBuffer);



        StringBuilder stringBuilder =  new StringBuilder("abcdefg");
        stringBuilder.append(123);
        System.out.println(stringBuilder);

        stringBuilder.insert(2,999);
        System.out.println(stringBuilder);

        stringBuilder.delete(1,3);
        System.out.println(stringBuilder);

        System.out.println("*******");
        stringBuilder.repeat(1,10);
        System.out.println(stringBuilder.toString());

        StringBuilder sb = new StringBuilder("Java编程学习");
        // 索引：0:J 1:a 2:v 3:a 4:编 5:程 6:学 7:习
        sb.repeat(1,10);
        System.out.println(sb.toString());


        StringBuilder ssb  = new StringBuilder("abcde").append("fg");
        ssb.repeat(1,10);
        System.out.println(ssb.toString());
        System.out.println(ssb);


        /**
         * issue java springBuilder & springBuffer
         * */
        StringBuffer sbb = new StringBuffer("abcxyz").append("springboot").repeat(1,10);
        System.out.println(sbb.toString());

        String xx = "a".repeat(10);
        System.out.println(xx);









        
    }
}

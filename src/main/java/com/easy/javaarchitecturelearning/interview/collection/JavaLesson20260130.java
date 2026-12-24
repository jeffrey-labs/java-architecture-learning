package com.easy.javaarchitecturelearning.interview.collection;


public class JavaLesson20260130 {
    public static void main(String[] args) {
        //JavaLesson20260130

        JavaLesson20260130 javaLesson20260130  = new JavaLesson20260130();
        System.out.println(javaLesson20260130.test());

    }

    public String test(){
        try {
            int i = 100;
            System.out.println("try方法里面执行的部分>>>>>>>>>>>" + "\n");
            return "hello world <<<<<<<<<<<<<<<<<" + " \n ";

        } catch (Exception ex) {

            System.out.println("catch执行的部分" + "  \n");
            return ex.getMessage();

        } finally {

            System.out.println("finally执行的部分>>>>>>>>>>>>>>" + "\n");
        }

//        System.out.println("Code executed after exiting try-catch-finally");
//        return "hello world >>>>>>>>>";

    }
}

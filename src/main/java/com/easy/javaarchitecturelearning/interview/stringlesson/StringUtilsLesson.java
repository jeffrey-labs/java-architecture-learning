package com.easy.javaarchitecturelearning.interview.stringlesson;

/***
 * StringBuffer: thread-safe (synchronized)
 * StringBuilder: not thread-safe
 *
 * */
public class StringUtilsLesson {
    public static void main(String[] args) {
        String str  = new String("this is a quesiton");
        StringBuffer stringBuffer = new StringBuffer("abcdefghijkl");
        stringBuffer.reverse();

        StringBuilder stringBuilder = new StringBuilder("abcdefghijkl");
        stringBuilder.reverse();
        System.out.println(stringBuilder);
        System.out.println(stringBuffer.toString());
    }
}

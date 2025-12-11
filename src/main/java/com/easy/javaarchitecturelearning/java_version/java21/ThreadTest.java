package com.easy.javaarchitecturelearning.java_version.java21;


//import static java.lang.StringTemplate.STR;
//import static java.util.FormatProcessor.FMT;

//import static java.lang.StringTemplate.STR;
//import static java.util.FormatProcessor.FMT;

import static java.lang.StringTemplate.STR;

public class ThreadTest {
    public static void main(String[] args) {
        System.out.println("******* Java21 *********");

        String name1  = " java21 ";
        int age1 = 33;

        /**
         * 方式一
         * **/
        // 危险！SQL 注入风险
        String query = "SELECT * FROM users WHERE name1 = '" + name1 + "'";

        // 繁琐
        String json = "{ \"name1\": \"" + name1 + "\", \"age1\": " + age1 + " }";


        System.out.println(json);


        /**
         * 方式二
         * */
        // 启用预览后

        String name = "World";
        String msg = """
        Hello, %s!
        """.formatted(name);
            System.out.println(msg);


        /**
         * 正确解决方法：启用 --enable-preview
         * */
        String name2 = "Alice";
        int age2 = 30;
        String json2 = """
            {
              "name": "%s",
              "age": %d
            }
            """.formatted(name2, age2);
        System.out.println(json2);


        // 使用 STR 字符串模板（预览特性）
        String message = STR."Hello \{name1}, you are \{age1} years old.";

        System.out.println(message);
    }
}

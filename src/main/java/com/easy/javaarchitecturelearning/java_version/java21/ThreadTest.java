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
         * Approach 1
         * **/
        // Dangerous! SQL injection risk
        String query = "SELECT * FROM users WHERE name1 = '" + name1 + "'";

        // Verbose
        String json = "{ \"name1\": \"" + name1 + "\", \"age1\": " + age1 + " }";


        System.out.println(json);


        /**
         * Approach 2
         * */
        // After enabling preview features

        String name = "World";
        String msg = """
        Hello, %s!
        """.formatted(name);
            System.out.println(msg);


        /**
         * Proper solution: enable --enable-preview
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


        // Using STR string template (preview feature)
        String message = STR."Hello \{name1}, you are \{age1} years old.";

        System.out.println(message);
    }
}

package com.easy.javaarchitecturelearning.java_version.demo;

import java.util.Scanner;

public class StreamTest03 {


    // Note: class name must be Main, without any package xxx declaration
    public static class Main {
        public static void main(String[] args) {
            Scanner in = new Scanner(System.in);
            // Note the difference between hasNext and hasNextLine
            while (in.hasNextInt()) { // Note: use while to handle multiple test cases
                int a = in.nextInt();
                int b = in.nextInt();
                System.out.println(a + b);
            }
        }
    }
}

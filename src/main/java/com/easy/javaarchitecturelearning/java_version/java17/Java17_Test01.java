package com.easy.javaarchitecturelearning.java_version.java17;

public class Java17_Test01 {

    // 1. Define a sealed interface
    public sealed interface Expr permits Constant, Add, Multiply {

    }

    record Constant(int value) implements Expr {}
    record Add(Expr left, Expr right) implements Expr {}
    record Multiply(Expr left, Expr right) implements Expr {}

    // 2. Evaluate the expression using pattern matching
    public static int eval(Expr expr) {
        return switch (expr) {
            case Constant c -> c.value();
            case Add a -> eval(a.left()) + eval(a.right());
            case Multiply m -> eval(m.left()) * eval(m.right());
        };
    }

    // 3. Test
    public static void main(String[] args) {
        Expr expr = new Add(new Constant(3), new Multiply(new Constant(4), new Constant(5)));
        System.out.println(eval(expr)); // Output: 23
    }
}

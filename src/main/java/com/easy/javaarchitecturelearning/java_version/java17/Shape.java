package com.easy.javaarchitecturelearning.java_version.java17;



public sealed class Shape
    permits Circle, Rectangle, Triangle{
}

 final class Rectangle extends Shape{}

 final class Circle extends  Shape{}

 non-sealed class Triangle extends Shape{}

// Alternative to complex enum + polymorphism scenarios
// Build finite state machines (e.g., order states: pending payment, shipped, completed)




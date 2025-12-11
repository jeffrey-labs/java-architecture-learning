package com.easy.javaarchitecturelearning.java_version.java17;



public sealed class Shape
    permits Circle, Rectangle, Triangle{
}

 final class Rectangle extends Shape{}

 final class Circle extends  Shape{}

 non-sealed class Triangle extends Shape{}

//替代 enum + 多态的复杂场景
//构建有限状态机（如订单状态：待支付、已发货、已完成




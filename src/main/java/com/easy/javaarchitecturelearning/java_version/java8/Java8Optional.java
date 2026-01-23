package com.easy.javaarchitecturelearning.java_version.java8;

import lombok.Builder;

import java.util.Optional;

/**
 * Optional
 *         关键点回顾
 *         核心思路：Optional 通过 “封装可能为 null 的对象”+“显式处理 null 场景”，从语法层面避免直接操作 null，从而解决 NPE；
 *         核心用法：
 *         封装：Optional.ofNullable(obj)（兼容 null / 非 null）；
 *         取值：map链式调用替代多层 if-null；
 *         兜底：orElse/orElseGet/orElseThrow处理 null 场景；
 *         避坑核心：
 *         避免用isPresent() + get()（回到传统 if-null）；
 *         仅将 Optional 作为方法返回值，不做参数 / 成员变量；
 *         嵌套取值用flatMap避免 Optional 嵌套。
 * */
public class Java8Optional {
    public static void main(String[] args) {



    }

    public String getUserCity(User user){
        return Optional.ofNullable(user)
                .map(User::getName)
//                .map(User::getCity)
//                .map(User::getAddress)
                .orElse("未知");
    }
}

@Builder
class User{


    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "User{" +
               "name='" + name + '\'' +
               ", address='" + address + '\'' +
               ", city='" + city + '\'' +
               '}';
    }

    String name;
    String address;
    String city;
}

@Builder
class City{


    public double getArea() {
        return area;
    }

    public void setArea(double area) {
        this.area = area;
    }

    public int getPeople() {
        return people;
    }

    public void setPeople(int people) {
        this.people = people;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "City{" +
               "name='" + name + '\'' +
               ", people=" + people +
               ", area=" + area +
               '}';
    }

    String name;
    int people;
    double area;
}

package com.easy.javaarchitecturelearning.java_version.demo;

import lombok.Builder;
import lombok.Data;
import lombok.ToString;
import java.util.Comparator;
import java.util.List;

public class StreamTest01 {

    public static void main(String[] args) {
        var a1 = Person.builder().age(10).name("apple").build();
        var a2 = Person.builder().age(20).name("orange").build();
        var a3 = Person.builder().age(15).name("blue").build();

        List<Person> personList = List.of(a1, a2, a3);
        var rest1  =  personList.stream().sorted(Comparator.comparingInt(Person::getAge).reversed()).toList();
        System.out.println(rest1);

        var rest2  =  personList.stream().sorted(Comparator.comparing(Person::getName)).toList();
        System.out.println(rest2);
    }
}


@Data
@Builder
@ToString
class Person{
    int age;
    String name;
}
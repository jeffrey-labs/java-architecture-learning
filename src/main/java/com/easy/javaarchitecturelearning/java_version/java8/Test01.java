package com.easy.javaarchitecturelearning.java_version.java8;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.aot.hint.TypeReference;
import org.springframework.cglib.beans.BeanMap;
import tools.jackson.databind.ObjectMapper;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class Test01 {

    public static void main(String[] args) {


        List<String> stringList = List.of("apple", "banana", "cat", "dog", "elasticsearch", "flag fastapi");

        stringList.forEach(System.out::println);

        System.out.println("**********");

        stringList.stream()
                .filter(str -> str.length() > 8)
                .forEach(System.out::println);


        List<Integer> numbers = Arrays.asList(1,2,3,4);
        var result = numbers.stream()
                .map(x ->  x * x)
                .filter(x -> x > 0)
                .reduce(0, Integer::sum);
        System.out.println("sum: "+  result);


        List<Integer> numbers_res = Arrays.asList(1, 2, 3, 4, 5);
// 求平方和
        int to = numbers_res.stream()
                .map(x -> x * x)
                .filter(x -> x > 0)
                .reduce(0, Integer::sum);
        System.out.println(to);


        HashMap<Integer,String> maps  = new HashMap<>();
        maps.put(1, "apple");
        maps.put(2, "blue");
        maps.put(3,"cat");
        maps.put(4,"avax");
        maps.put(5, "coffee");


        ObjectMapper objectMapper = new ObjectMapper();

        Object convertres =  objectMapper.convertValue(maps, Object.class);

        System.out.println(convertres);


        /**
         * Java8 函数式编程 + 响应式编程
         *      1 lambda表达时
         *      2 函数式接口
         *      3 Stream API
         *      4 方法的饮用
         *      5 默认方法
         *      6 新的日期时间 java.time
         *      7 optional类 npe
         *      8 允许重复注解
         *      9 类型注解
         *
         * Java9
         *  JPMS（Java Platform Module System）
         *  解决JAR地狱问题
         *  实现强封装
         *  提升启动速度和内存效率
         *
         *Java10
         *   局部变量类型推断
         *
         *
         *
         *
         *
         * **/


//        Runnable r = new Runnable() {
//            @Override
//            public void run() {
//                System.out.println("Hello!!!!");
//            }
//        };
//
//        Runnable rjava8 = () -> System.out.println("Hello");
    }
}
@Data
class Test{

    public Test(){

    }

    public Integer id;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String name;

    @Override
    public String toString() {
        return "Test{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }

}



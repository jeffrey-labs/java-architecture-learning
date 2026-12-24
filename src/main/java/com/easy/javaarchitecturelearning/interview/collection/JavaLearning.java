package com.easy.javaarchitecturelearning.interview.collection;

import lombok.Builder;
import lombok.Data;

import java.util.*;
import java.util.stream.Stream;

/**
 * Java Learning
 *
 * */
public class JavaLearning {

    public static String str =  "this is desciption for java language !!!!";

    public static void main(String[] args) {

        System.out.println(str);

        /**
         * 8 primitive data types: short/int/long/float/double/byte/char/boolean
         * */
        int a  =  100;
        int b  =  100;
        System.out.println(a == b);

        Integer a2 =  200;
        Integer b2  = 200;

        System.out.println(a2 == b2);
        System.out.println(a2.compareTo(b2));
        System.out.println(a2.equals(b2));



        Integer a3 =  Integer.MAX_VALUE;
        Integer b3 = Integer.MIN_VALUE;
        System.out.println("a3 value: "+ a3 + " \n"+ "b3 value: " + b3);

        Long a4 = 100L;
        Long b4 = 100L;

        System.out.println(a4 == b4);
        System.out.println(a4.equals(b4));
        System.out.println(a4.compareTo(b4));
 

        /**
         * Comparison of hashCode and equals
         *  If equals returns true, hashCode must be equal
         *  If hashCode is equal, equals is not necessarily true (constant-time hash lookup: O(1) time complexity)
         *  If compareTo returns 0, equals is true, and vice versa
         *
         *  Without hashCode: requires full comparison instead of direct hash bucket indexing
         *
         * */

        System.out.println(b4.hashCode());

        float a5 = 3.14f;
        float b5 = 3.14f;
        System.out.println(a5 == b5);

        Float a6 = 3.14f;
        Float b6 = 3.14f;
        System.out.println(a6.equals(b6));
        System.out.println(a6.compareTo(b6));
        System.out.println(a6.hashCode());
        System.out.println(b6.hashCode());

        /**
         * equals: compares the memory addresses of two objects (by default)
         * hashCode: generates a hash value from the object's memory address -> same address yields the same hash value
         *
         * */


        double a7 = 3.1415926;
        double b7 = 3.1415926;
        System.out.println(a7 == b7);

        Double a8 =  3.1415926;
        Double b8 =  3.1415926;
        System.out.println(a8.equals(b8));
        System.out.println(a8.compareTo(b8));

        short  a9 = 10;
        byte a10 = 100;
        char a11  = 'c';
        boolean a12 = Boolean.FALSE;
        System.out.println("short value:"+a9 +"\n"+"byte value:"+a10+"\n" + "char value:"+a11+"\n" +"boolean value:"+a12 );


        /**
         * Reference types: String / arrays / Collections framework / StringBuilder / StringBuffer
         *
         * */

        String x1 = "this is question";
        String y1 = "this is another question";
        String x2 = "this is question";
        System.out.println(x1.equals(x2));
        System.out.println(x1.compareTo(x2));
        System.out.println(x1.hashCode() == x2.hashCode());
        System.out.println(x1.equals(y1));
        String x3  = x2;
        System.out.println(x3.hashCode() == x1.hashCode());

        int [] arr =  {1,2,3,4,5,6};
        System.out.println(arr.length);

        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }


        /**
         * String: immutable character sequence
         *  StringBuilder: not thread-safe
         *  StringBuffer: thread-safe
         *
         * */

        StringBuffer stringBuffer = new StringBuffer("12345678");

        stringBuffer.append(9);
        System.out.println(stringBuffer);

        stringBuffer.reverse();
        System.out.println(stringBuffer);

        stringBuffer.append("ceshi");
        stringBuffer.append(3.1415f);
        stringBuffer.append(false);
        System.out.println(stringBuffer);

        stringBuffer.insert(2, "ddd");
        System.out.println(stringBuffer);



        StringBuilder stringBuilder =  new StringBuilder("abcdefg");
        stringBuilder.append(123);
        System.out.println(stringBuilder);

        stringBuilder.insert(2,999);
        System.out.println(stringBuilder);

        stringBuilder.delete(1,3);
        System.out.println(stringBuilder);

        System.out.println("*******");
        stringBuilder.repeat(1,10);
        System.out.println(stringBuilder.toString());

        StringBuilder sb = new StringBuilder("Java program learning");
        // Index: 0:J 1:a 2:v 3:a ...
        sb.repeat(1,10);
        System.out.println(sb.toString());


        StringBuilder ssb  = new StringBuilder("abcde").append("fg");
        ssb.repeat(1,10);
        System.out.println(ssb.toString());
        System.out.println(ssb);


        /**
         * issue java springBuilder & springBuffer
         * */
        StringBuffer sbb = new StringBuffer("abcxyz").append("springboot").repeat(1,10);
        System.out.println(sbb.toString());

        String xx = "a".repeat(10);
        System.out.println(xx);


        /**
         *
         * Ways to declare multidimensional arrays
         * */
        int[] arr01_1 = {1,2,3,4,5,6};
        int[] arr01_2 = new int[2];
        int[] arr01_3 =new int[] {};

        int[][] second_arr = new int[1][1];
        second_arr[0][0] =  1;

        int[][][] three_arr = new int[3][3][3];
        three_arr[0][0][0]  =1;

        System.out.println("请输入您的考试成绩:");
//        Scanner sc  =  new Scanner(System.in);
        int score = 90;
//        int score =  sc.nextInt();

        if(score < 60){
            System.out.println("不及格");
        }else if( score < 90){
            System.out.println("良好");
        }else if(score >= 90){
            System.out.println("优秀");
        }
        System.out.println("查询结束～！");


        int i = 0;
        int sum = 0;
        while(i < 100){
            i++;
            sum += i;
        }
        System.out.println(sum);

        int j =  100;
        int total = 0;
        do{
            total += j;
            j--;
        }while (j >= 0 );

        System.out.println(total);


//        Scanner scanner = new Scanner(System.in);
//        String input  = scanner.next();
        String input =  "a";

        switch (input) {
            case "a":
                System.out.println("a");
                break;
            case "b":
                System.out.println("b");
                break;
            case "c":
                System.out.println("c");
                break;
//            default:
//                System.out.println("have no found");
//                break;
        }
//        scanner.close();


        Person p1  = Person.builder().name("apple").age(16).height(183.5f).build();
        Person p2 =  Person.builder().name("orange").age(20).height(166.7f).build();

        List<Person> personList = List.of(new Person("tim", 19, 199.6f),
                new Person("blue", 22, 175.3f));

        List<Person> people = new ArrayList<>();
        people.add(p1);
        people.add(p2);

        List<Person> target = Stream.of(personList, people).flatMap(Collection::stream).toList();

        var result = target.stream().sorted(Comparator.comparing(Person::getAge)).toList();

        System.out.println(result);

        var result_name = target.stream().sorted(Comparator.comparing(Person::getName).reversed()).toList();
        System.out.println(result_name);



        /***
         * Collections
         * Collections framework learning: List, Set, Map
         * */
        HashMap<Integer, String> map  =  new HashMap();
        map.put(1,"ceshi");
        System.out.println(map);
    }
}


@Builder
@Data
class Person{
    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Person person = (Person) o;
        return age == person.age && Float.compare(height, person.height) == 0 && Objects.equals(name, person.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, age, height);
    }

    @Override
    public String toString() {
        return "Person{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", height=" + height +
                '}';
    }

    String name;
    int age;
    float height;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public float getHeight() {
        return height;
    }

    public void setHeight(float height) {
        this.height = height;
    }


}

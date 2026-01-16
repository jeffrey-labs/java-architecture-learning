package com.easy.javaarchitecturelearning.interview;


import lombok.Builder;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.util.JSONPObject;
import java.sql.SQLOutput;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import static aQute.bnd.annotation.headers.Category.json;

/**
 * Java集合框架：
 *  Collection
 *      List Set Queue
 *          ArrayList/LinkedArrayList / LinkedhashSet
 *  Map
 *      HashMap / LinkedHashMap / HashTable / Queue
 *
 * */
public class JavaCollectionLeanring {

    public static void main(String[] args) {


        System.out.println("Collection leanring");
        List<Student> objectsList  = new ArrayList<>();
        objectsList.add(new Student("Dipi", 19, 188.5f));

        List<Student> target_studentlist =  Stream.of(new Student("Jeffery", 16, 188.5f),
                new Student("robin", 18, 166.5f),
                new Student("Queenie", 40, 168.5f)).toList();

        ObjectMapper objectMapper  = new ObjectMapper();

        var result  = objectMapper.writeValueAsString(target_studentlist);

        System.out.println(result);

        Collection collection  = new ArrayList();
        collection.add("100");
        collection.add("100");
        collection.add("100");
        System.out.println(collection);

        collection = new HashSet();
        collection.add(11);
        collection.add(11);
        System.out.println(collection);

        HashMap<Integer,String> hashMap = new HashMap<>();
        hashMap.put(1001,"english");
        hashMap.put(1002,"meth");
        hashMap.put(1003,"chinese");
        hashMap.put(1004,"pyhsical");


        System.out.println(hashMap);


        /***
         *Collection:
         *      List
         *          ArrayList
         *          LinkedList
         *          linkedArrayList
         *      Set
         *          HashSet
         *          LinkedHashSet
         *      Queue
         *
         *Map
         *   HashMap
         *   LinkedHashMap
         *
         * */

        LinkedHashMap<String,String> linkedHashMap = new LinkedHashMap<>();
        linkedHashMap.put("1001","this is question");
        linkedHashMap.put("1002","this is question");
        System.out.println(linkedHashMap);

        LinkedHashSet linkedHashSet = new LinkedHashSet<>();
        linkedHashSet.add(111);
        linkedHashSet.add(111);
        linkedHashSet.addLast(222);
        System.out.println(linkedHashSet);


        ArrayList<String> arrayList  = new ArrayList<>();
        ArrayList<Student> astudenList  = new ArrayList<>();

        LinkedList<String> linkedList  = new LinkedList<>();
        LinkedList<Student> studentLinkedList = new LinkedList<>();


//        HashMap hashMap= new HashMap();

    }
}

@Builder
class Student{
    String name;
    int age;
    float height;

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", height=" + height +
                '}';
    }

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

@Builder
class Lesson{
    public Integer getNum() {
        return num;
    }

    public void setNum(Integer num) {
        this.num = num;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    @Override
    public String toString() {
        return "Lesson{" +
                "num=" + num +
                ", subject='" + subject + '\'' +
                '}';
    }

    public Lesson(Integer num, String subject) {
        this.num = num;
        this.subject = subject;
    }

    Integer num;
    String subject;
}

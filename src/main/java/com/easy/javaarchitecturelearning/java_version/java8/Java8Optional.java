package com.easy.javaarchitecturelearning.java_version.java8;

import lombok.Builder;

import java.util.Optional;

/**
 * Optional
 *         Key takeaways review
 *         Core idea: Optional wraps a potentially null object and enforces explicit null handling, avoiding direct null operations at the syntax level to prevent NPEs.
 *         Core usage:
 *         Wrapping: Optional.ofNullable(obj) (handles both null and non-null);
 *         Extracting: chained map calls replace nested if-null checks;
 *         Fallback: orElse / orElseGet / orElseThrow handle null cases;
 *         Pitfalls to avoid:
 *         Avoid using isPresent() + get() (falls back to traditional if-null);
 *         Only use Optional as a method return type, not as a parameter or field;
 *         Use flatMap for nested extractions to avoid nested Optionals.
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

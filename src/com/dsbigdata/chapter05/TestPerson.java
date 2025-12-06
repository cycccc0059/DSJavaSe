package com.dsbigdata.chapter05;

public class TestPerson {
    public static void main(String[] args) {
        Person p1 = new Person("zhangsan",18);
        Person p2 = new Person("zhangsan",18);
        System.out.println(p1.equals(p1));
        //System.out.println(p1.equals(null));
        p2.age =28;
        System.out.println(p1.equals(p2));
        System.out.println(p1.toString());
    }
}

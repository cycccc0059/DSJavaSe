package com.dsbigdata.chapter04.segment01;

public class Person {
    String name;
    int age;

    Person(String name,int age){
        this.name = name;
        this.age = age;
    }
    public void intro(){
        System.out.println("我是"+name+",我的年龄是"+age);
    }
}

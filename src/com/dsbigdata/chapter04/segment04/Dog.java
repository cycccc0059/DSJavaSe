package com.dsbigdata.chapter04.segment04;

public class Dog extends Animal{

    //定义构造器
    //无参构造器
    public Dog(){

    }

    //有参构造器
    public Dog(String name){
        this.name = name;
    }

    @Override
    public void shout() {
        System.out.println(name+"的叫声是汪汪。");
    }
}

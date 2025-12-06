package com.dsbigdata.chapter04.segment04;

public abstract class Animal {
    String name;
    public abstract void shout();

    public void Eat(){
        System.out.println(name+"正在吃饭。");
    }
}

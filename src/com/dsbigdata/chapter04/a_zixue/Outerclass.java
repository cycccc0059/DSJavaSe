package com.dsbigdata.chapter04.a_zixue;

public class Outerclass {
    private String name;
    private int age;

    // 无参构造器
    public Outerclass() {
    }

    public Outerclass(String name, int age) {
        this.name = name;
        this.age = age;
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

    public void InitSystem(){
        System.out.println("外部类初始化。");
    }

//    // 静态成员内部类
//    static class Innerclass{
//        public void sayHi(){
//            System.out.println("你好世界");
//
//        }
//    }

    // 非静态成员内部类
//    class Innerclass{
//        public void sayHi(){
//            System.out.println("你好世界");
//
//        }
//    }
        //局部内部类
    public void eat(){
        class Innerclass{
            public void sayHi(){
                System.out.println("你好世界。");
            }
        }
        new Innerclass().sayHi();
    }

}


package com.dsbigdata.chapter04.a_zixue;

public class Test01 {
    public static void main(String[] args) {
        Outerclass l1 = new Outerclass("cyx",20);
        int name = l1.getAge();
        //引用静态成员内部类
//        Outerclass.Innerclass l2 =new Outerclass.Innerclass();
//        l2.sayHi();
        //非静态成员内部类
//        Outerclass.Innerclass l3 = new Outerclass().new Innerclass();
//        l3.sayHi();

        // 局部静态类
        Outerclass l4 = new Outerclass();
        l4.eat();






    }
}

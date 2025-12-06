package com.dsbigdata.chapter05;

public class TestMyDate {
    public static void main(String[] args) {
        MyDate d1 = new MyDate(1990,1,1);
        MyDate d2 = new MyDate(1990,1,1);
        // 判断地址相不相等 false
        System.out.println(d1 == d2);
        // 重写equals 方法之后，比较内容是否相等 true
        System.out.println(d1.equals(d2));
        //重写toString方法，打印出的不再是哈希code
        System.out.println(d1);
    }
}

package com.dsbigdata.chapter03;

public class ArrayMemory {
    public static void main(String[] args) {
// 引用变量（栈区）指向数组对象（堆区）
        int[] numbers = new int[3]; // 这一行发生了什么？

// 修改数组内容
        numbers[0] = 100;

// 引用传递
        int[] copy = numbers; // 复制的是地址，不是内容！
        copy[1] = 200;
        copy[0] = 300;

        System.out.println(numbers[1]); // 猜猜输出什么？
        System.out.println(numbers[0]);
        System.out.println(copy[0]);
    }
}

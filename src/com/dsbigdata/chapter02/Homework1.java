package com.dsbigdata.chapter02;

import java.util.Scanner;

public class Homework1 {
    //输入一个整数 n，计算 1~n 的累加和
    //输出所有偶数
    //判断是否为质数
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("请输入一个整数：（输入负数退出）");
            int n = scanner.nextInt();
            if (n < 0) {
                System.out.println("输入的数字有误，结束");
                break;
            }
            int sum = 0;
            System.out.println("输出所有小于等于"+n+"的偶数：");
            for (int i = 1; i <= n; i++) {
                sum += i;
                if (i % 2 == 0) {
                    System.out.println("偶数：" + i);
                }
            }
            System.out.println("1~" + n + "的累加和为：" + sum);

            System.out.println("质数判断开始");
            if (n == 1) {
                System.out.println(n + "不是质数");
            } else if (n == 2) {
                System.out.println(n + "是质数");
            } else {
                boolean isPrime = true;
                for (int i = 2; i < n; i++)// 存在除1和自身以外的数，则不是质数
                    if (n % i == 0) {
                        isPrime = false;
                        break;//找到i一个除数，则不是质数
                    }
                    else {//循环一直进行到i=n-1，没有找到除数，则n是质数
                        isPrime = true;
                    }
                System.out.println(n + (isPrime ? "是质数" : "不是质数"));
            }
        }
        // 关键修改：将 scanner.close() 移到 while 循环外面
        scanner.close();
    }
}
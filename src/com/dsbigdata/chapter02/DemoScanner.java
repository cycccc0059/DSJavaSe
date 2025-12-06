package com.dsbigdata.chapter02;

import java.util.Scanner;

public class DemoScanner {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while (true){
            System.out.println("请输入您的年龄：（输入负数退出）");
            int age = scanner.nextInt();
            if (age <0){
                System.out.println("输入的数字有误，结束");
                break;
            }
            else if (age < 18){
                System.out.println("你是未成年人");
            }
            else{
                System.out.println("你是成年人");
            }
        }
    }
}

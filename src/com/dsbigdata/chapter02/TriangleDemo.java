package com.dsbigdata.chapter02;

import java.util.Scanner;

public class TriangleDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("请输入三角形的行数：（输入负数退出）");
            int n = scanner.nextInt();
            if (n < 0) {
                System.out.println("输入的数字有误，结束");
                break;
            }
            for (int i = 1; i <= n; i++) {
                for (int k = 1; k <= n - i; k++) {
                    System.out.print(" ");
                } ; // 输出空格，不换行
                for (int j = 1; j <= 2 * i - 1; j++) {
                    System.out.print("*");
                }
                System.out.println();
            }
        }
    }
}

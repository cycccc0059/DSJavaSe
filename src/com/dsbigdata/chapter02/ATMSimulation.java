package com.dsbigdata.chapter02;

import java.util.Scanner;

public class ATMSimulation {
    public static void main(String[] args) {
        System.out.println("欢迎来到ATM机");
        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入您的账号：");
        String account = scanner.next();
        System.out.println("请输入您的密码：");
        String password = scanner.next();
        System.out.println("登录成功");
        while (true) {
            System.out.println("共有四种可选操作：(存款，取款，查询余额,退出)");
            System.out.println("请选择您的操作：");
            String operation = scanner.next();
            switch (operation) {
                case "存款":
                    break;
                case "取款":
                    break;
                case "查询余额":
                    break;
                case "退出":
                    System.out.println("欢迎下次光临");
                    scanner.close();
                    return;
                default:
                    System.out.println("输入的选项有误");
            }
        }
    }
}

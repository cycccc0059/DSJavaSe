package com.dsbigdata.chapter02;

public class WhileXunHuan {
    public static void main(String[] args) {
        int i = 1;
//        while (i <= 5) {
//            System.out.println("第"+i+"次循环");
//            i++;
//        }
        do {
            System.out.println("第"+i+"次循环");
            i++;
        } while (i <= 5);
    }
}

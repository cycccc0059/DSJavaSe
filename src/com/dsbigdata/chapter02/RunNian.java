package com.dsbigdata.chapter02;

public class RunNian {
    public static void main(String[] args) {
        int year = 2024;
        String result = (year%4==0 && year%100!=0 ) || (year%400)==0 ? "是闰年" : "不是闰年";
        System.out.println(result);
    }
}

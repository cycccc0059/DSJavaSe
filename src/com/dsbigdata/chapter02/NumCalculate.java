package com.dsbigdata.chapter02;

public class NumCalculate {
    public static void main(String[] args) {
        int a = 10;
        int b = 20;
        boolean isagtb = a > b;
        System.out.println(a + b);
        System.out.println(a - b);
        System.out.println(a * b);
        System.out.println(10.0/b); // 直接用a/b会得到0，因为int除法结果是int，所以要改成10.0/b
        System.out.println(isagtb);

        int num = 85;
        char grade = num >= 90 ? 'A' :
                num >= 80 ? 'B' :
                num >= 70 ? 'C' :
                num >= 60 ? 'D' : 'E';

        System.out.println(grade);
    }
}

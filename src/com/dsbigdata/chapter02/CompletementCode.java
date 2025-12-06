package com.dsbigdata.chapter02;

public class CompletementCode {
    public static void main(String[] args) {
        int num1 = 5;
        int num2 = -5;
        System.out.println("5的32位补码"+String.format("%32s",
                Integer.toBinaryString(num1)).replace(" ", "0"));
        System.out.println("-5的32位补码"+String.format("%32s",
                Integer.toBinaryString(num2)).replace(" ", "0"));


        int result = num1 + num2;
        System.out.println("5+-5的结果是"+result);
           System.out.println("0的补码是"+String.format("%32s",
                Integer.toBinaryString(result)).replace(" ", "0"));
    }
}

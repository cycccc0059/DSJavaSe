package com.dsbigdata.chapter04.segment01;

public class TestInt {
    double num;
    public TestInt(double num) {
        this.num = num;
    }

    public double getNum() {
        return num;
    }

    public void setNum(double num) {
        this.num = num;
    }

    public static void main(String[] args) {
        TestInt num1 = new TestInt(4);
        System.out.println(num1.getNum());


    }
}

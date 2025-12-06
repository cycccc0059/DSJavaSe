package com.dsbigdata.chapter04.segment02;

public class Triangle {
    double height;
    double base;

    public Triangle(double base,double height){
        this.base = base;
        this.height = height;
    }

    public double areaCalculate(){
        return base * height / 2;
    }
}

package com.dsbigdata.chapter04.segment01;

public class Car {
    String brand;
    String color;
    double price;

    Car(String brand, String color, double price) {
        this.brand = brand;
        this.color = color;
        this.price = price;
    }

    public void run() {
        System.out.println(color + "的汽车开始运行...");
    }
    public void show() {
        System.out.println("汽车品牌是：" + brand + "，颜色是：" + color + "，价格是：" + price);
    }

}

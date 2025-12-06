package com.dsbigdata.chapter04.segment01;

public class Phone {
    String brand;
    String type;
    double price;

    Phone(String brand,String type,double price){
        this.brand = brand;
        this.type = type;
        this.price = price;
    }

    void Call(){
        System.out.println(brand+"手机请拨打电话");
    }

    void Message(){
        System.out.println("请发送短信");

    }

    void Info(){
        System.out.println("手机型号是："+brand+type+",价格为"+price);
    }
}

package com.dsbigdata.chapter02;

public class ShoppingCalculator {
    public static void main(String[] args) {
        // 商品价格（单位：分）
        short price1 = 199;  // 1.99元
        short price2 = 250;  // 2.50元
        short price3 = 399;  // 3.99元

        // 计算总价（单位：分）
        int totalCent = price1 + price2 + price3;
        System.out.println("总价（分）：" + totalCent);

        // 转换为元（演示强制类型转换）
        double totalYuan = totalCent / 100.0;  // 100.0确保转double
        System.out.println("总价（元）：" + totalYuan);

        // 计算折扣价（8折）
        double discount = 0.8;
        double discountPrice = totalYuan * discount;

        // 显示结算信息（演示与String转换）
        String product1 = "巧克力";
        String product2 = "牛奶";
        String product3 = "饼干";

        System.out.println("\n===== 购物结算单 =====");
        System.out.println(product1 + "：" + price1/100.0 + "元");
        System.out.println(product2 + "：" + price2/100.0 + "元");
        System.out.println(product3 + "：" + price3/100.0 + "元");
        System.out.println("-------------------");
        System.out.println("原价总计：" + totalYuan + "元");
        System.out.println("折扣（" + discount*10 + "折）：" + discountPrice + "元");
        System.out.println("-------------------");
        System.out.println("实际支付：" + discountPrice + "元");
    }
}

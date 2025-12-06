package com.dsbigdata.chapter05;

import java.util.Arrays;

public class TestGoods {
    public static void main(String[] args) {
        Goods[] goods = {
                new Goods("《西游记》",90),
                new Goods("《红楼梦》",140),
                new Goods("《水浒传》",130),
                new Goods("《三国演义》",120)
        };

        //排序前 输入的顺序
        for (Goods g:goods){
            System.out.println(g);
        }

        //排序
        Arrays.sort(goods);

        //排序后
        for (Goods g:goods){
            System.out.println(g);
        }

    }
}

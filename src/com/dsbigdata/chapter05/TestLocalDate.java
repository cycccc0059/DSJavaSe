package com.dsbigdata.chapter05;

import java.time.LocalDate;

public class TestLocalDate {
    public static void main(String[] args) {
        LocalDate today = LocalDate.now();
        System.out.println("今天："+today);
        // 创建指定日期的静态方法 LocalDate.of
        LocalDate birthdaydate = LocalDate.of(2003,12,23);
        int day1 = today.getDayOfYear();
        System.out.println("距年初已经过了"+day1+"天。");
    }

}

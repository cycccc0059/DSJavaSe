package com.dsbigdata.chapter05;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class TestCalender {
    //生成未来n个月的日历视图
    public static void PrintCalender(int year,int month,int monthsToPrint){
        LocalDate date = LocalDate.of(year,month,1);
        DateTimeFormatter monthFormatter = DateTimeFormatter.ofPattern("MMMM yyyy");
        for (int i = 0; i < monthsToPrint; i++) {
            System.out.println("\n"+date.format(monthFormatter).toUpperCase());
            System.out.println("日  一  二  三  四  五  六");
            int firstDayOfMonth = date.getDayOfWeek().getValue()%7;
            // 打印月份开始的空格  为什么是打印三个空格？
            for (int j = 0; j < firstDayOfMonth; j++) {
                System.out.print("   ");
            }

            //返回该月有多少天
            int daysInMonth = date.lengthOfMonth();
            //打印日历，每周换一次行
            for (int day = 1; day <= daysInMonth; day++) {
                System.out.printf("%3d ", day);
                if ((day+firstDayOfMonth)%7 ==0){
                    System.out.println();
                }
            }

            date = date.plusMonths(1);

        }

    }

    public static void main(String[] args) {
        PrintCalender(2025,7,3);
    }
}

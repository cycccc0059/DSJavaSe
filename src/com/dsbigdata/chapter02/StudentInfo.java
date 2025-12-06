package com.dsbigdata.chapter02;

public class StudentInfo {
    public static void main(String[] args) {
        String name = "caiyuxi";
        byte age = 22;
        char sex = '女';
        boolean isExcellent = true;

        float mathScore = 90.5f;
        double chineseScore = 80.5;
        double averageScore = (mathScore + chineseScore) / 2;

        System.out.println("******学生信息******");
        System.out.println("姓名：" + name);
        System.out.println("年龄：" + age + "岁");
        System.out.println("性别：" + sex);
        System.out.println("是否优秀：" + isExcellent);
        System.out.println("数学成绩：" + mathScore);
        System.out.println("语文成绩：" + chineseScore);
        System.out.println("平均成绩：" + averageScore);

        //成绩提高5分
        mathScore += 5;
        chineseScore += 5;
        averageScore = (mathScore + chineseScore) / 2;
        System.out.println("******提升后的成绩******");
        System.out.println("数学成绩：" + mathScore);
        System.out.println("语文成绩：" + chineseScore);
        System.out.println("平均成绩：" + averageScore);
    }
}

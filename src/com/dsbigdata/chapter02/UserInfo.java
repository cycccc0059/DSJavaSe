package com.dsbigdata.chapter02;

public class UserInfo {
    public static void main(String[] args) {
        String userName = "caiyuxi";
        String userAge = "22";
        String userEmail = "caiyuxi@163.com";
        final int  MAX_LOGIN_ATTEMPTS = 5;
        System.out.println("用户名：" + userName);
        System.out.println("年龄：" + userAge);
        System.out.println("邮箱：" + userEmail);
        System.out.println("最大登录次数：" + MAX_LOGIN_ATTEMPTS);
    }
}

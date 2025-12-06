package com.dsbigdata.chapter07;

public class BankWithDrawDemo {
    public static void main(String[] args) {
        Account account = new Account("123456", 10000);
        System.out.println(account);
//        new WithdrawThread("丈夫",account,5000).start();
//        new WithdrawThread("妻子",account,4000).start();


        // 创建丈夫线程：每次取3000，循环取钱
        new Thread(() -> {
            while (true) {
                new WithdrawThread("丈夫", account, 3000).run(); // 直接调用run()，复用取钱逻辑
                try {
                    Thread.sleep(500); // 避免线程太密集，便于观察
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }).start();

        // 创建妻子线程：每次取2000，循环取钱
        new Thread(() -> {
            while (true) {
                new WithdrawThread("妻子", account, 2000).run();
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }).start();
    }
}



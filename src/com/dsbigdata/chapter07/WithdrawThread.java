package com.dsbigdata.chapter07;

public class WithdrawThread extends Thread{
    //每次取钱多少
    private double amount;
    private Account account;


    public WithdrawThread(String name,Account account,double amount){
        super(name);
        this.amount = amount;
        this.account = account;
    }

    @Override
    public void run() {
        synchronized (account){
            if (account.getBalance()>=amount){
                while ((getName().equals("丈夫")&&!account.isFirstTurn) //当前是丈夫，但是应该妻子取
                        ||(getName().equals("妻子")&&account.isFirstTurn)){// 当前是妻子，但应该丈夫取
                    try {
                        account.wait();
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
                //打印谁正在取钱
                System.out.println(getName()+"正在取钱"+amount);
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                //取钱后的余额
                account.setBalance(account.getBalance()-amount);
                System.out.println(getName()+"取钱成功："+account.getBalance());
                account.isFirstTurn = !account.isFirstTurn;
                System.out.println("切换到下一人，唤醒等待线程。");
                account.notifyAll();
            }else {
                System.out.println(getName()+"余额不足，取钱失败");
            }
            //通知其他线程
            account.notifyAll();

            }
        }
    }

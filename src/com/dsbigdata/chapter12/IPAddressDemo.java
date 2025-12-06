package com.dsbigdata.chapter12;

import java.net.InetAddress;
import java.net.UnknownHostException;

public class IPAddressDemo {
    public static void main(String[] args) {
        try {
            InetAddress localHost = InetAddress.getLocalHost();
            System.out.println("本地主机名："+localHost.getHostName());
            System.out.println("本地IP地址："+localHost.getHostAddress());
        } catch (UnknownHostException e) {
            e.printStackTrace();
        }
    }
}

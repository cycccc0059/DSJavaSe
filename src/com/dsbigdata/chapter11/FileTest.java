package com.dsbigdata.chapter11;

import java.io.File;

public class FileTest {
//    File file = new File("D:/data/1.txt");
//    File file2 = new File("test.txt");

    public static void main(String[] args) {
        File dir = new File("D:/");
        File[] files = dir.listFiles();
        for (File file:files) {
            System.out.println("完整路径："+file.getAbsolutePath());
        }


        String[] list = dir.list();
        for (String name:list){
            System.out.println(name);
        }
    }


}

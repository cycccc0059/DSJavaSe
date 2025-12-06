package com.dsbigdata.chapter11;

import java.io.File;
import java.io.IOException;

public class FileStructureDemo {
    public static void main(String[] args) {
        File baseDir = new File("E:/IOTest");
        if (!baseDir.exists()){
            baseDir.mkdir();
            System.out.println("创建基础目录："+baseDir);
        }

        //创建一级子目录
        File dir1 = new File(baseDir,"dir1");
        if (!dir1.exists()){
            dir1.mkdir();
            System.out.println("创建一级子目录");
        }

        //创建二级子目录
        File dir2 = new File(dir1,"dir2");
        if (!dir2.exists()){
            dir2.mkdir();
            System.out.println("创建二级子目录");
        }

        //创建三级子目录
        File dir3  = new File(dir2,"dir3");
        if (!dir3.exists()){
            dir3.mkdir();
            System.out.println("创建三级子目录");
        }

        //创建文件
        File file = new File(dir2,"test.txt");
        if (!file.exists()){
            try {
                file.createNewFile();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            System.out.println("创建文件："+file);
        }
    }
}

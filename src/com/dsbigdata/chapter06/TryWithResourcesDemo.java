package com.dsbigdata.chapter06;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class TryWithResourcesDemo {
    public static void main(String[] args) {
        try (FileInputStream file = new FileInputStream("不存在的文件.txt")){
            int data = file.read();
            while (data !=-1){
                System.out.println((char) data);
                data = file.read();
            }
        } catch (IOException e) {
            System.out.println("文件错误："+e.getMessage());
        }
        // 这样就不用写finally了，try 后面用小括号
    }
}

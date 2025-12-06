package com.dsbigdata.chapter09;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

public class ListDemo {
    public static void main(String[] args) {
//        List<String> fileDrawer = new ArrayList<>();
//        fileDrawer.add("文件1");
//        fileDrawer.add("文件2");
//        fileDrawer.add("文件3");
//        Iterator<String> zhiZhen = fileDrawer.iterator();
//        while (zhiZhen.hasNext()){
//            System.out.println(zhiZhen.next());
//        }
//        System.out.println(fileDrawer);
//        // 修改文件 都是用索引去操作
//        //fileDrawer.set(3,"文件4");
//        //删除元素
//        String remove = fileDrawer.remove(2);
//        // 查找元素位置
//        int index = fileDrawer.indexOf("文件2");
//        System.out.println(fileDrawer.get(index));

        LinkedList<String> beadDrawer = new LinkedList<>();

        //特有方法
        beadDrawer.addFirst("首珠");
        beadDrawer.addLast("尾珠");
        System.out.println(beadDrawer);
        beadDrawer.add("中间珠子1");
        beadDrawer.add("中间珠子2");
        System.out.println(beadDrawer);
        //再次添加尾珠，看看具体添加位置
        beadDrawer.addLast("尾珠2");

        //checkPositionIndex  验证索引是否合法



    }
}

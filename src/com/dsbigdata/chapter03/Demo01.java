package com.dsbigdata.chapter03;
//元素查找
public class Demo01 {
    public static void main(String[] args) {
        int[] numbers = {1,5,67,9,3};
        int target = 5;
        int index = -1;
        //遍历查找
        for (int i = 0; i < numbers.length; i++) {  //时间复杂度O(n)
            if (numbers[i] == target) {
                index = i;
                break;
            }
        }
        System.out.println(index);

        //二分查找 ：数据必须有序
    }
}

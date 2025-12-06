package com.dsbigdata.chapter03;

import java.util.Arrays;
//冒泡的时间复杂度是O(n^2)
public class MaoPao {
    public static void main(String[] args) {

        int[] arr = {5, 3, 8, 4, 2};

//        for (int i = 0; i < arr.length - 1; i++) {
//            for (int j = 0; j < arr.length - 1 - i; j++) {//-i是因为冒泡排序每次比较的元素都是从0到n-1-i，i是已经排好序的元素，所以每次比较的元素数量减1
//                if (arr[j] > arr[j + 1]) {
//                    // 交换元素
//                    int temp = arr[j];
//                    arr[j] = arr[j + 1];
//                    arr[j + 1] = temp;
//                }
//            }
//        }
//        System.out.println(Arrays.toString(arr));
//        for (int i = 0; i < arr.length - 1; i++) {
//            boolean flag = false;
//            for (int j = 0; j < arr.length - 1 - i; j++) {
//                if (arr[j] > arr[j + 1]) {
//                    // 交换元素
//                    int temp = arr[j];
//                    arr[j] = arr[j + 1];
//                    arr[j + 1] = temp;
//                    flag = true;
//                }
//            }
//            if (!flag) {
//                break;
//            }
//        }

        // 加强版排序算法
        int lastSwap = arr.length - 1;//记录 “上一轮循环中最后一次发生交换的索引”，用于缩小下一轮的比较范围
        for (int i = 0; i < arr.length - 1; i++) {
            int currentLastSwap = 0;//记录 “当前轮循环中最后一次发生交换的索引”，每轮开始时重置为 0
            for (int j = 0; j < lastSwap; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    currentLastSwap = j;
                }
            }
            lastSwap = currentLastSwap;
            if (lastSwap == 0) break;
        }
        System.out.println(Arrays.toString(arr));

        //双向冒泡排序
        int left = 0;
        int right = arr.length - 1;
        boolean swapped;

        while (left < right) {
            swapped = false;

            // 从左到右冒泡
            for (int i = left; i < right; i++) {
                if (arr[i] > arr[i + 1]) {
                    int temp = arr[i];
                    arr[i] = arr[i + 1];
                    arr[i + 1] = temp;
                    swapped = true;
                }
            }
            right--;

            if (!swapped) break;

            // 从右到左冒泡
            for (int i = right; i > left; i--) {
                if (arr[i] < arr[i - 1]) {
                    int temp = arr[i];
                    arr[i] = arr[i - 1];
                    arr[i - 1] = temp;
                    swapped = true;
                }
            }
            left++;

            if (!swapped) break;
        }
    }
}

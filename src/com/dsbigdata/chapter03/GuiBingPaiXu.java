package com.dsbigdata.chapter03;

import java.util.Arrays;

public class GuiBingPaiXu {
    public static void main(String[] args) {
        int[] arr = {5, 3, 8, 4, 2};
        int left = 0;
        int right = arr.length - 1;
        mergeSort(arr, 0, arr.length - 1);
        System.out.println(Arrays.toString(arr));
    }

    public static void mergeSort(int[] arr, int left, int right) {

        if (left < right) {
            int mid = left + (right - left) / 2;

            // 分治：分别排序左右两部分
            mergeSort(arr, left, mid);
            mergeSort(arr, mid + 1, right);

            // 合并：将两个有序数组合并
            merge(arr, left, mid, right);
        }
    }

    private static void merge(int[] arr, int left, int mid, int right) {
        // 创建临时数组
        int[] temp = new int[right - left + 1];
        int i = left;
        int j = mid + 1;
        int k = 0;

        // 比较左右两部分元素，按顺序放入临时数组
        while (i <= mid && j <= right) {
            if (arr[i] <= arr[j]) {
                temp[k++] = arr[i++];
            } else {
                 temp[k++] = arr[j++];
            }
        }

        // 将剩余元素复制到临时数组
        while (i <= mid) {
            temp[k++] = arr[i++];
        }

        while (j <= right) {
            temp[k++] = arr[j++];
        }

        // 将临时数组复制回原数组
        for (i = 0; i < temp.length; i++) {
            arr[left + i] = temp[i];
        }
    }
}

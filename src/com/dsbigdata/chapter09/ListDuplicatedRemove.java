package com.dsbigdata.chapter09;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ListDuplicatedRemove {
    public static void main(String[] args) {
        List<Integer> num = new ArrayList<>();
        num.add(1);
        num.add(2);
        num.add(2);
        num.add(3);
        num.add(3);
        num.add(3);

        List<Integer> newNum = removeDuplicates(num);
        System.out.println(newNum.size());
        for (Integer i:newNum
             ) {
            System.out.println(i);

        }
    }
    public static <T> List<T> removeDuplicates(List<T> list){
        Set<T> set = new HashSet<>(list);
        return new ArrayList<>(set);
    }


}

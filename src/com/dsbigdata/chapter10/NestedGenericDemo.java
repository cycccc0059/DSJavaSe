package com.dsbigdata.chapter10;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class NestedGenericDemo {
    public static void main(String[] args) {
        //泛型的嵌套
        Map<String, ArrayList<Citizen>> familyMap  = new HashMap<>();

        // 创建家庭成员
        ArrayList<Citizen> liuFamily = new ArrayList<>();
        liuFamily.add(new Citizen("大刘"));
        liuFamily.add(new Citizen("中刘"));
        liuFamily.add(new Citizen("小刘"));

        //添加到家庭地图中
        familyMap.put("大刘",liuFamily);
        //遍历嵌套泛型
        Set<Map.Entry<String, ArrayList<Citizen>>> entries = familyMap.entrySet();
        for (Map.Entry<String,ArrayList<Citizen>> entry:entries){
            System.out.println("户主是:"+entry.getKey());
            System.out.println("家庭成员有："+entry.getValue());

        }



    }
}

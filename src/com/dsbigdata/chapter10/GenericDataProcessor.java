package com.dsbigdata.chapter10;

import java.util.ArrayList;
import java.util.List;

public class GenericDataProcessor {
    public static void main(String[] args) {
        List<NumberDataItem> numberDataItems = new ArrayList<>();
        numberDataItems.add(new NumberDataItem("d1",10.5));
        numberDataItems.add(new NumberDataItem("d2",20.5));
        numberDataItems.add(new IntegerNumberItem("d3",30.5));

        System.out.println("平均值："+processNumberData(numberDataItems));
    }

    /**
     * 求取平均值
     * @param numberDataItems
     * @return
     */

    //上限通配符，也可以传NumberDataItem的子类
    private static double processNumberData(List<? extends NumberDataItem> numberDataItems) {
        double sum  = 0;
        for (NumberDataItem item:numberDataItems
             ) {
            sum+= item.getValue();

        }
        return sum / numberDataItems.size();
    }

}

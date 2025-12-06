package com.dsbigdata.chapter10;

public class NumberDataItem extends DataItem{
    public double value;

    public NumberDataItem(String id,double value) {
        super(id);
        this.value = value;
    }

    public double getValue() {
        return value;
    }
}

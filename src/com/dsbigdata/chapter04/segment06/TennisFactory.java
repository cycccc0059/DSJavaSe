package com.dsbigdata.chapter04.segment06;

public class TennisFactory {
    public static Tennis createTennis(String type){
        if (type.equals("Wilson")){
            return new Wilsontennis();
        } else if (type.equals("Bablot")) {
            return new BablotTennis();
        } else if (type.equals("Yonnex")) {
            return new YonnexTennis();
        }else{
            throw new IllegalArgumentException("未知网球品牌");
        }

    }
}

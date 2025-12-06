package com.dsbigdata.chapter04.segment06;

public class TestTennis {
    public static void main(String[] args) {
        Tennis t1 = TennisFactory.createTennis("Wilson");
        t1.makeracket();
    }
}

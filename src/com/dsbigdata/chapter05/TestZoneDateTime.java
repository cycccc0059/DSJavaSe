package com.dsbigdata.chapter05;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;

public class TestZoneDateTime {
    public static void main(String[] args) {
        LocalDateTime beijingTimenow = LocalDateTime.now();
        ZonedDateTime beijingTime = ZonedDateTime.of(beijingTimenow, ZoneId.of("Asia/Shanghai"));
        System.out.println("北京时间："+beijingTime);
    }

}

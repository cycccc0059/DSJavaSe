package com.dsbigdata.exe;

import java.util.ArrayList;
import java.util.List;

public class PrimeNumberTest {
    public static void main(String[] args) {
        PrimeNumber p = new PrimeNumber();
        ArrayList<Integer> primeNumbers = p.getPrimeNumber(200);
        System.out.println("0-200间的素数："+primeNumbers);
    }
}

package com.dsbigdata.exe;

import java.util.ArrayList;

public class PrimeNumber {
    public ArrayList<Integer> getPrimeNumber(int n) {
        ArrayList<Integer> primeNum = new ArrayList<>();
        if (n < 2) {
            return primeNum;
        }
        for (int i = 2; i < n; i++) {
            if (isPrime(i)) {
                primeNum.add(i);
            }
        }
        return primeNum;
    }

    private boolean isPrime(int num) {
        if (num < 2) {
            return false;
        }

        if (num == 2) {
            return true;
        }

        for (int i = 2; i < Math.sqrt((double) num) + 1; i++) {
            if (num % i == 0)
                return false;
        }
        return true;
    }
}

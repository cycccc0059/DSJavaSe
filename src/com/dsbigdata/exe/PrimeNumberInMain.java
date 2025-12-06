package com.dsbigdata.exe;

public class PrimeNumberInMain {
    public static void main(String[] args) {
        for (int i = 2; i <200 ; i++) {
            boolean isPrime = true;
            if  (i ==2){
                isPrime = true;
            }else {
                for (int j = 2; j < Math.sqrt((double) i)+1; j++) {
                    if (i%j==0){
                        isPrime = false;
                        break;
                    }
                }
            }
            if (isPrime){
                System.out.println(i);
            }

        }
    }
}

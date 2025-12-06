package com.dsbigdata.chapter10;

public class Citizen {
    private String name;
    public Citizen(String name){
        this.name = name;
    }

    @Override
    public String toString() {
        return name;
    }
}

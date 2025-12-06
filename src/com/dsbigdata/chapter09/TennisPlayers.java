package com.dsbigdata.chapter09;

import java.util.Objects;

public class TennisPlayers {

    String playerName;
    int age;
    private Gender gender;

    public TennisPlayers(String playerName, int age, Gender gender) {
        this.playerName = playerName;
        this.age = age;
        this.gender = gender;
    }

    public String getPlayerName() {
        return playerName;
    }

    public void setPlayerName(String playerName) {
        this.playerName = playerName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }



    public void setGender(Gender gender) {
        this.gender = gender;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        TennisPlayers that = (TennisPlayers) o;
        return age == that.age && Objects.equals(playerName, that.playerName) && gender == that.gender;
    }

    @Override
    public int hashCode() {
        return Objects.hash(playerName, age, gender);
    }

    @Override
    public String toString() {
        return "TennisPlayers{" +
                "playerName='" + playerName + '\'' +
                ", age=" + age +
                ", gender=" + gender +
                '}';
    }
}

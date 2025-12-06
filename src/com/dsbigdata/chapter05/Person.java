package com.dsbigdata.chapter05;

public class Person {
    String name;
    int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public boolean equals(Object obj) {
        //1.自反性
        if (this == obj) return true;
        //2.空指针判断
        if (this == null) return false;
        //3.类型判断
        if (this.getClass() != obj.getClass()) return true;
        //4.内容比较,前三个都比较完了再比较内容。如果前面有满足条件的，会有返回值
        Person p = (Person) obj;
        return this.name.equals(p.name)&& this.age == p.age;
    }

    @Override
    public String toString() {
        return "Person{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
    }
}

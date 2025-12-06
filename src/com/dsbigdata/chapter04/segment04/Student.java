package com.dsbigdata.chapter04.segment04;

import java.util.ArrayList;

public class Student {
    private String name;
    private int studentid;
    private double score;

    public Student(){}

    public Student(String name, int studentid, double score) {
        this.name = name;
        this.studentid = studentid;
        this.score = score;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getStudentid() {
        return studentid;
    }

    public void setStudentid(int studentid) {
        this.studentid = studentid;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public void CalculateStudents(ArrayList<Student> students){
        for (int i = 0; i < students.size(); i++) {
            Student s = students.get(i);
            System.out.println("姓名："+s.getName()+"，学号："+s.getStudentid()+"，成绩是："+s.getScore());


        }
    }


}

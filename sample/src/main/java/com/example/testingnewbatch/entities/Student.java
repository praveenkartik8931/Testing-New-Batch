package com.example.testingnewbatch.entities;

public class Student {
    
    private String name;
    private int id;
    private String courseName;
    private int score;

    public Student(int id, String name, String courseName, int score){
        this.id = id;
        this.name = name;
        this.courseName = courseName;
        this.score = score;
    }

    public int getId() {
        return id;
    }

    public String getName(){
        return name;
    }

    public String courseName(){
        return courseName;
    }

    public int getScore(){
        return score;
    }

    public String toString(){
        return "Student id: "+id+" name: "+name+" has joined for the course: "+courseName;
    }
}

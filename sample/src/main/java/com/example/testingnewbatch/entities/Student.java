package com.example.testingnewbatch.entities;

public class Student {
    
    private String name;
    private int id;
    private String courseName;

    public Student(int id, String name, String courseName){
        this.id = id;
        this.name = name;
        this.courseName = courseName;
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

    public String toString(){
        return "Student id: "+id+" name: "+name+" has joined for the course: "+courseName;
    }
}

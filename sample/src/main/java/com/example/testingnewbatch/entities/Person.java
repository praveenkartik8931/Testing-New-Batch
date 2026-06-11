package com.example.testingnewbatch.entities;

public class Person {

    public int age; // default 0
    private String name; // default null
    private String gender; // default null
    
    public static String message;

    public Person(int age, String name, String gender){
        this.age = age;
        this.name = name;
        this.gender = gender;
        this.message = "";
    }

    public void talk(){
        System.out.println("Hello there, I'm "+name);
    }

    public void talk(String message) {
        System.out.println(name+ " says "+message);
    }

    public void talk(int message){
        System.out.println(name+ " has the number: "+message);
    }
    
    public String toString(){
        return name+" who's of age: "+age+" says: "+message;
    }

}
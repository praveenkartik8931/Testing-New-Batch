package com.example.testingnewbatch.entities;

import com.example.testingnewbatch.interfaces.Shape;

public class Circle implements Shape{
    
    private int radius;//0
    private final float pi = 3.14f;

    public Circle(int radius){
        super();
        this.radius = radius;
    }

    /**
     * Method to find area of circle
     */
    public float area(){
        return pi * radius * radius;
    }

    /**
     * ToString representation of circle class object
     */
    public String toString(){
        return "Circle";
    }

    @Override
    public int perimeter() {
        return (int) (2 * pi * radius);
    }

}

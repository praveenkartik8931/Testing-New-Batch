package com.example.testingnewbatch.entities;

import com.example.testingnewbatch.interfaces.Shape;

public class Square implements Shape{
    
    int length;

    public Square(int length){
        super();
        this.length = length;
    }

    /**
     * Method to find area of a square
     */
    public float area() {
        return length * length;
    }

    /**
     * toString representation of square
     */
    public String toString(){
        return "Square";
    }

    @Override
    public int perimeter() {
        return 4 * length;
    }
}

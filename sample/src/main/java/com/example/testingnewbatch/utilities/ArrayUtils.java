package com.example.testingnewbatch.utilities;

public class ArrayUtils {
    
    // A collection or group of similar 'type' data
    int[] inputArray;

    public ArrayUtils(int[] inputArray){
        this.inputArray = inputArray;
    }

    public void printArray(){
        System.out.print("[");
        for(int i=0;i<inputArray.length;i++){
            if(i<inputArray.length-1)
                System.out.print(inputArray[i]+", ");
            else
                System.out.print(inputArray[i]);
        }
        System.out.print("]");
    }

    public void updateArray(int[] arrayValues) throws Exception{
        if(arrayValues.length >= inputArray.length)
            throw new Exception("Arrays are of different sizes");
        for(int i=0;i<inputArray.length;i++){
            inputArray[i] =arrayValues[i];
        }
    }
}

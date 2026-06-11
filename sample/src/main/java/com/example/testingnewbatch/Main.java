package com.example.testingnewbatch;

import java.util.LinkedHashMap;
import java.util.Map;

import com.example.testingnewbatch.entities.Student;
import com.example.testingnewbatch.interfaces.Shape;
import com.example.testingnewbatch.utilities.ArrayUtils;
import com.example.testingnewbatch.utilities.CollectionsUtils;

public class Main {
    public static void main(String[] args) {
        
        // Adding two numbers and providing the output
         // Declare two numbers
        // int a; // requesting our system to create a variable of type integer
        // int b; // requesting our system to create a variable of type integer
        // int c; // requesting our system to create a variable of type integer
        // // assign numbers to the variables
        // a = 3; // requesting our system to assign a value to our variable
        // b = 5; // requesting our system to assign a value to our variable
        // // Add the numbers
        // // Store the result
        // c = a + b;
        // Display the result
        // System.out.println("The addition result is : "+c);


        // Person divya= new Person();
        // Person susmitha = new Person();
        // Person venkat = new Person();

        // Person divya= new Person(25, "Divya", "Female");
        // Person susmitha = new Person(23, "Susmitha", "Female");
        // Person venkat = new Person(22, "Venkat", "Male");

        // Person.message = "Hello";

        // System.out.println(divya);
        // System.out.println(susmitha);
        // Person.message = "Hi";
        // System.out.println(divya);
        // System.out.println(venkat);
        // Person.message = "Howdy!";
        // System.out.println(divya);
        // System.out.println(susmitha);
        // System.out.println(venkat);

        // divya.talk();
        // susmitha.talk();
        // venkat.talk();

        // divya.talk("I'm learning");
        // susmitha.talk("I'm taking notes");
        // venkat.talk("I'm programming");

        // divya.talk(5);
        // susmitha.talk(7);
        // venkat.talk(8);

        // susmitha.age = 30;

        // Shape shape = new Circle(5);
        // printArea(shape);

        // shape = new Square(6);
        // printArea(shape);

        // int[] arr = new int[5];
        // arr[0]=1;
        // arr[1]=2;
        // arr[2]=3;
        // arr[3]=4;
        // arr[4]=5;
        // ArrayUtils arrayUtils = new ArrayUtils(arr);
        // arrayUtils.printArray();

        // System.out.print("[");
        // try{
        //     for(int i=0;i<5;i++){
        //         System.out.print(arr[i]+", ");
        //     }
        // } catch(ArrayIndexOutOfBoundsException ex){
        //     ex.printStackTrace();
        //     System.err.println(ex.getMessage());
        // } catch(Exception e2){
        //     e2.printStackTrace();
        // }
        // System.out.print("]");
        // System.out.println();

        // List<String> listOfStrings = new ArrayList<String>();
        // CollectionsUtils collectionsUtils = new CollectionsUtils(listOfStrings);
        // collectionsUtils.addString("Divya");
        // collectionsUtils.addString("Susmitha");
        // collectionsUtils.addString("Venkat");
        // collectionsUtils.addString("Praveen");
        // collectionsUtils.printList(listOfStrings);

        // // Remove string
        // collectionsUtils.removeString("Praveen");
        // collectionsUtils.printList(listOfStrings);

        // // Contains all check
        // try {
        //    List<String> subList = new ArrayList<String>();
        //    subList.add("Divya");
        //    subList.add("Susmitha");
        //    boolean result = collectionsUtils.containsAllElements(subList);
        //    System.out.println("Are all elements present in the list: "+result);
        // }catch(Exception ex){
        //     ex.printStackTrace();
        // }

        // // Replace example
        // collectionsUtils.replaceString(2, "Praveen");
        // collectionsUtils.printList(listOfStrings);

        // collectionsUtils.replaceString(1, "Venkat");
        // collectionsUtils.printList(listOfStrings);

        // // clear example
        // collectionsUtils.clearList();
        // collectionsUtils.printList(listOfStrings);


        // List<String> linkedListOfStrings = new LinkedList<String>();
        
        // CollectionsUtils linkListUtils = new CollectionsUtils(linkedListOfStrings);
        // linkListUtils.addString("Divya");
        // linkListUtils.addString("Susmitha");
        // linkListUtils.addString("Venkat");
        // linkListUtils.addString("Praveen");
        // linkListUtils.printList(linkedListOfStrings);
        
        //  // Remove string
        // linkListUtils.removeString("Praveen");
        // linkListUtils.printList(linkedListOfStrings);

        // // Contains all check
        // try {
        //    List<String> subList = new ArrayList<String>();
        //    subList.add("Divya");
        //    subList.add("Susmitha");
        //    boolean result = linkListUtils.containsAllElements(subList);
        //    System.out.println("Are all elements present in the list: "+result);
        // }catch(Exception ex){
        //     ex.printStackTrace();
        // }

        // // Replace example
        // linkListUtils.replaceString(2, "Praveene");
        // linkListUtils.printList(linkedListOfStrings);

        // linkListUtils.replaceString(1, "Venkat");
        // linkListUtils.printList(linkedListOfStrings);

        // // clear example
        // linkListUtils.clearList();
        // linkListUtils.printList(linkedListOfStrings);

        Map<String, Student> studentsMap = new LinkedHashMap<String, Student>();
        Student student0 = new Student(0, "Susmitha", "Testing Manual and Automation");
        Student student1 = new Student(1, "Venkat", "Testing Manual and Automation");
        Student student2 = new Student(2, "Divya", "Testing Manual and Automation");

        CollectionsUtils collectionsUtils = new CollectionsUtils(studentsMap);
        collectionsUtils.addEntry("Susmitha", student0);
        collectionsUtils.addEntry("Venkat", student1);
        collectionsUtils.addEntry("Divya", student2);

        try{
            collectionsUtils.displayMap();
        } catch(Exception ex){
            ex.printStackTrace();
        }
        
        //throw and throws key word usage demo
        Map<String, Student> studentsMap2 = null;
        CollectionsUtils collectionsUtils2 = new CollectionsUtils(studentsMap2);
        try {
            collectionsUtils2.getValue("Susmitha");
        } catch (Exception e) {
            // TODO Auto-generated catch block
            System.err.println(e.getMessage());
            e.printStackTrace();
        }
    }

    private static void printArea(Shape shape){
        System.out.println(shape+"'s area is: "+shape.area());
    }
}
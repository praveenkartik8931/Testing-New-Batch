package com.example.testingnewbatch.utilities;

import java.util.List;
import java.util.Map;

import com.example.testingnewbatch.entities.Student;

public class CollectionsUtils {

    private List<Integer> list;
    private List<String> listOfString;
    private Map<String, Student> studentsMap;

    // public CollectionsUtils(List<Integer> list){
    //     this.list = list;
    // }

    public CollectionsUtils(List<String> listOfString){
        this.listOfString = listOfString;
    }

    public CollectionsUtils(Map<String, Student> studentsMap){
        this.studentsMap = studentsMap;
    }

    public void addEntry(String key, Student value){
        if(this.studentsMap == null)
            return;
        this.studentsMap.put(key, value);
    }

    public Student getValue(String key) throws Exception{
        if(this.studentsMap == null)
            throw new Exception("Map is null or empty, can't retrieve the said key's value");            

        return this.studentsMap.get(key);
    }

    public void displayMap() throws Exception{
        System.out.println("Map entries are: ");
        for(String key: this.studentsMap.keySet()){
            Student value = getValue(key);
            System.out.println(value);
        }
    }

    public boolean removeEntry(String key, Student value){
        if(this.studentsMap == null)
            return false;
        return this.studentsMap.remove(key, value);
    }

    public void addNumber(int number){
        if(list == null)
            return;
        // 1,2,3,4,5
        // input number -6
        list.add(number); // Null pointer exception
        // 1,2,3,4,5,6
    }

    public void addString(String strToAdd) {
        if(listOfString == null)
            return;
        listOfString.add(strToAdd);
    }

    public void printList(List<String> list){
        System.out.print("[");
        for(String item: list){
            if(list.indexOf(item) < list.size()-1)
                System.out.print(item+", ");
            else
                System.out.print(item);
        }
        System.out.print("]");
        System.out.println();
    }

    public void removeNumber(int index){
        if(list == null)
            return;
        // 1,2,3,4,5
        // list.contains(number) - false (if 6 is provided)
        // !list.contains(number) - true 
        list.remove(index);
    }

    public void removeString(String strToRemove) {
        if(listOfString == null)
            return;
        if(listOfString.contains(strToRemove))
            listOfString.remove(strToRemove);
        else {
            System.err.println("No such string: "+strToRemove+ " to be remove from the list");
        }
    }

    public boolean containsAllElements(List<String> sublist) throws Exception{
        if(sublist == null)
            throw new Exception("Sublist provided is null");
        // Praveen, Susmita, Divya, Venkat are in oringal list of strings
        // Praveen, Susmita, Venkat  is the sublist
        // result - true 
        return listOfString.containsAll(sublist);
    }

    public String getString(int index) {
        if(listOfString == null)
            return null;
        // array[5], array[4]
        // list.get(5), list.get(4)
        return listOfString.get(index);
    }

    public void replaceString(int index, String strToReplace){
        if(listOfString == null)
            return;
        // Praveen, Susmita, Divya, Venkat are in oringal list of strings
        // 2, Kundurthi
        // Praveen, Susmita, Kundurthi, venkat
        listOfString.set(index, strToReplace);
    }

    public void clearList(){
        if(listOfString == null)
            return;
        // Praveen, Susmita, Divya, Venkat are in oringal list of strings
        listOfString.clear();
        // [] empty list
    }
}

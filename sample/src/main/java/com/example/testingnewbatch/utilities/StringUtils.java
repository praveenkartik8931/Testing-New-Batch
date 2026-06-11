package com.example.testingnewbatch.utilities;

public class StringUtils {
    
    String inputString;
    StringBuilder sBuilder;

    public StringUtils(String inputString){
        this.inputString = inputString;
    }

    // immutable and read only
    public void updateInputString(String theUpdate){
        StringBuilder sBuilder = new StringBuilder(inputString);

        // My Name is Praveen
        // 0 - M
        // N - n
        // Praveen
        sBuilder.replace(0, sBuilder.length(), theUpdate);
    }

    public void concatenate(String strToAdd){
        sBuilder = new StringBuilder(inputString);
        // My Name is
        // strToAdd - Praveen
        // result = My Name is Praveen
        sBuilder.append(strToAdd);
    }

    public void stringReplace(String match, String strToReplace){

        // My Name is Praveen, Praveen is providing a lecture
        // match - Praveen
        // strToReplace - Venkat
        // result = My Name is Venkat
        this.inputString.replace(match, strToReplace);
    }

    public String getSubString(int start, int end) {
        // My Name is Venkat
        // start - 11
        // end - 16
        return this.inputString.substring(start, end);
    }

    public void replaceStringWithRegex(String pattern, String strToReplace) {
        // Your trip is planned on 11-Jun-2026, you will get a call from the driver on 10-Jun-2026
        // dd-MMM-yyyy
        // 15-Jun-2026
        // Your trip is planned on 15-Jun-2026, you will get a call from the driver on 15 -Jun-2026
        this.inputString.replaceAll(pattern, strToReplace);
    }
}

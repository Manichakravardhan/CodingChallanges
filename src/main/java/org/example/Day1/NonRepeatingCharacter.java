package org.example.Day1;

public class NonRepeatingCharacter {
    public static void main(String[] args) {
        String value = "geeksforgeeks";
        String result = "";

        for(int i=0;i<value.length();i++) {
            if(result.indexOf(value.charAt(i)) != 0) {
                result += value.charAt(i);
            } else {
            }
        }
    }
}

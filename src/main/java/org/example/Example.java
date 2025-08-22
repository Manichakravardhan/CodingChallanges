package org.example;

public class Example {

    //input=aaabb
           // output=a3b2a1

    public static void main(String[] args) {

        String input = "aaabb";

        StringBuilder result = new StringBuilder("");
        int count = 1;
        char intialCharacter = input.charAt(0);

        for(int i=1;i<input.length();i++) {

            //System.out.println(input.charAt(i));

            char c = input.charAt(i);
            if(intialCharacter != c) {
                result = result.append(intialCharacter).append(count);
                intialCharacter = input.charAt(i);
                count = 1;
            } else {
                ++count;
            }
        }


        System.out.println(result);
    }
}

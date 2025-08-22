package org.example.Day1;

public class LongestCommonPrefix {

    // ex: flower,  flow, flight
    //common prefix will be fl, for the all the list of strings
    // common prefix is mostly decided from short length for a string here it should be flow.

    // reduce the number of comparisions by considering compare with the smallest string as the size of the input increases

    public static void main(String[] args) {
        String[] words = {"flow", "flowers","flight"};
        //iterate through the list and find the smallest string

        int minValue = Integer.MAX_VALUE;
        for(int i=0;i<words.length;i++) {
            if(words[i].length() < minValue) {
                minValue = words[i].length();
            }
        }

        //after calculating the minimum word length iterate only that length in each string

        String prefix = words[0];
        String result = "";

       for(int i=0;i<words.length;i++) {
           int j = 0;
           while(j < minValue) {
               if(words[i].charAt(j) != prefix.charAt(j)) {
                   break;
               }
           }
       }

       System.out.println(result);
    }

}

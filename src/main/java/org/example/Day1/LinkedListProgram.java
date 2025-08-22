package org.example.Day1;

import java.util.stream.Stream;

public class LinkedListProgram {
    public static void main(String[] args) {


        String s1 = "anagram";
        String s2 = "agaram";

        int[] array = new int[26];

        for(int i=0;i<s1.length();i++) {
            int index = s1.charAt(i) - 'a';
            array[index]++;
        }

        for(int i=0;i<s2.length();i++) {
            int index = s1.charAt(i) - 'a';
            array[index]--;
        }

        for(int i=0;i<array.length;i++) {
            if(array[i] > 0) {
                System.out.println("not anagrams");
            }
        }

    }
}

package org.example.Day1;

public class SpacePermutations {

    public static void main(String[] args) {
        String input = "ABC";
        generateWithSpaces(input, "", 0);
    }

    private static void generateWithSpaces(String input, String output, int index) {
        // Base case: if we reach the last character, print the output
        if (index == input.length() - 1) {
            System.out.println(output + input.charAt(index));
            return;
        }

        // Option 1: Add current character without space
        generateWithSpaces(input, output + input.charAt(index), index + 1);

        // Option 2: Add current character with space
        generateWithSpaces(input, output + input.charAt(index) + " ", index + 1);
    }
}
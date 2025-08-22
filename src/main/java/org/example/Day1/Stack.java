package org.example.Day1;

public class Stack {
    static int top;
    static int[] integerArray = new int[5];
    public static void main(String[] args) {
        //Take array as data structure to accomodate elements
        // add push,pop,peek
        // to track the occupancy of element sin array

        push( 10);
        push( 5);
        push( 5);
        push( 7);

    }

    public static boolean isEmpty(int[] array) {
       return top < 0;
    }

    public static void push(int value) {
        integerArray[top] = value;
    }

    static int peek(int[] array) {
        return 0;
    }

    static void pop(int[] array) {

    }
}

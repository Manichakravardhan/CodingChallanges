package org.example.Day1.stack;

import java.util.Stack;
import java.util.TreeSet;

public class ReverseStackRecursion {
    public static void main(String[] args) {
        Stack<Integer> stack = new Stack<>();

        stack.push(10);
        stack.push(12);
        stack.push(14);
        stack.push(13);
        stack.push(6);
        stack.push(5);

        reverseStack(stack);
        while(!stack.isEmpty()) {
            System.out.println(stack.pop());
        }


    }

    private static void reverseStack(Stack<Integer> stack) {

        if(!stack.isEmpty()) {
            int value = stack.pop();
            reverseStack(stack);
            insertAtBottom(stack, value);
        }
    }

    private static void insertAtBottom(Stack<Integer> stack, int value) {
        if(!stack.isEmpty()) {
            int a = stack.pop();
            insertAtBottom(stack, value);
            stack.push(a);
        } else {
            stack.push(value);
        }
    }
}

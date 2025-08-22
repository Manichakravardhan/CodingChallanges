package org.example.Day1.customexceptions;

public class SalaryInvalidException extends RuntimeException{

    public SalaryInvalidException(String message) {
        System.out.println("Enter value greater than 0");
    }
}

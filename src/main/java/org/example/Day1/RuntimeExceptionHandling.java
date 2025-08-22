package org.example.Day1;


import org.example.Day1.customexceptions.SalaryInvalidException;

public class RuntimeExceptionHandling {

    public static void main(String[] args) {
        Employee emp1 =  new Employee("Daniel", "IT",0.0f);
        try{
            RuntimeExceptionHandling.validate(emp1);
        } catch (SalaryInvalidException sie){
            System.out.println("Enter value greater than 0");
        }

    }

    static void validate(Employee employee) {
        if(employee.getSalary() <= 0) {
            throw new SalaryInvalidException("Enter value greater than 0");
        }
    }

}

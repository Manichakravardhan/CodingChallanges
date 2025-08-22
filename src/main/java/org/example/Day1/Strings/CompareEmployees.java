package org.example.Day1.Strings;


import org.example.Day1.Employee;

import java.util.*;
import java.util.stream.Collectors;

public class CompareEmployees {

    public static void main(String[] args) {
        Employee emp1 =  new Employee("Mani", "Computer science", 3500F);
        Employee emp2 =  new Employee("Senha", "Computer science", 3500F);
        Employee emp3 =  new Employee("Akshu", "Computer science", 3500F);

        ArrayList<Employee> list = new ArrayList<>();
        list.add(emp1);
        list.add(emp2);
        list.add(emp3);
        Collections.sort(list);

       Map<String, List<Employee>> length = list.stream().collect(Collectors.groupingBy(Employee::getDepartmentName));
       System.out.println(length);


        PriorityQueue<Employee> pq = new PriorityQueue<>((e1, e2) -> e1.compareTo(e2));
    }
}

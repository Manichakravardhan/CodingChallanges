package org.example.Day1;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Java8StreamsLearn {

    public static void main(String[] args) {


        List<String> names = Arrays.asList("John", "Alexander", "Bob", "Cathy");
        names.sort((a,b) -> Integer.compare(a.length(), b.length()));
        System.out.println(names);

        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6);
        numbers.stream().filter(n -> n%2 == 0).map(n -> n*n).collect(Collectors.toList());
        System.out.println(numbers);

        List<String> repeated = List.of("mani", "chakra", "vardhan", "mani");
        Map<String, Long> map = repeated.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(map);

        HashSet value = repeated.stream().collect(Collectors.toCollection(HashSet::new));
        System.out.println(value);


        List<Employee> employees = List.of(
                new Employee("Alice", "2018-01-01"),
                new Employee("Bob", "2017-05-15"),
                new Employee("Charlie", "2019-12-20"),
                new Employee("David", "2016-12-01"),
                new Employee("Eve", "2018-07-01")
        );

        Map<String, List<Employee>> sortByJoiningDate = employees.stream().collect(Collectors.groupingBy(employee -> employee.joiningDateStr.substring(5,7  )));
        System.out.println("Hello" + sortByJoiningDate);

        Map<Character, Long> mapping = employees.stream().collect(Collectors.groupingBy(name -> name.getName().charAt(0), Collectors.counting()));

        mapping.forEach((firstCharacter, number) -> System.out.println(firstCharacter + " " + number));

        // Get the first 3 employees who joined early
        List<Employee> earlyEmployees = employees.stream()
                .sorted(Comparator.comparing(Employee::getJoiningDate)) // Sort by joining date
                .limit(3) // Get the first 3
                .toList(); // Collect into a List

    }

    static class Employee {
        private String name;
        private String joiningDateStr;

        public Employee(String name, String joiningDateStr) {
            this.name = name;
            this.joiningDateStr = joiningDateStr;
        }

        public String getName() {
            return name;
        }

        public String getJoiningDateStr() {
            return joiningDateStr;
        }

        public java.time.LocalDate getJoiningDate() {
            // Use a method to convert String to LocalDate (e.g., using java.time.LocalDate.parse)
            return java.time.LocalDate.parse(joiningDateStr, java.time.format.DateTimeFormatter.ISO_DATE);
        }
    }
}




package org.example.Day1;

import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.function.Function;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamEPAM {

    public static void main(String[] args) {

        //finding the longest string
        List<String> strings = Arrays
                .asList("apple", "banana", "cherry", "date", "grapefruit");

        Optional<String> value = strings.stream().max(Comparator.comparingInt(String::length));

        System.out.println(value);

        Optional<String> longestString = strings
                .stream()
                .max(Comparator.comparingInt(String::length));
        System.out.println(longestString);


        List<Person> persons = Arrays.asList(
                new Person("Zakry", 25),
                new Person("Bob", 30),
                new Person("Charlie", 35)
        );

        persons.stream().collect(Collectors.groupingBy(Person::getAge, Collectors.summingInt(Person::getAge)));

        persons.stream().mapToInt(Person::getAge).average().orElse(0);
        String str = "programming";

        Pattern pattern = Pattern.compile("\\d+");


        List<String> mapPerson = persons.stream().map(person -> {
            return person.name.length() > 5? person.name : null;
        }).collect(Collectors.toList());


        List<String> words = Arrays.asList("Java", "Stream", "API");
        String combined = words.stream().reduce("", (s1, s2) -> s1 + " " + s2);
        System.out.println(combined);


        List<String> words1 = Arrays.asList("apple", "banana", "apple", "cherry",
                "banana", "apple");

        words1.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));


        List<Integer> list1 = Arrays.asList(1, 2, 3, 4, 5);
        List<Integer> list2 = Arrays.asList(3, 4, 5, 6, 7);
        List<Integer> intersection = list1.stream()
                        .filter(list2::contains).collect(Collectors.toList());


        System.out.println(mapPerson);


        double averageAge = persons.stream()
                .mapToInt(Person::getAge)
                .average()
                .orElse(0);

        System.out.println(averageAge);


        //print true if you have prime number
        List<Integer> numbers = Arrays.asList(2, 4, 6, 8, 10, 11, 12, 13, 14, 15,16,18);
        System.out.println(numbers.stream().anyMatch(StreamEPAM::isPrime));

        List<Integer> listo = Arrays.asList(16,17,19);
        List<Integer> newList = Stream.concat(numbers.stream(), list1.stream()).collect(Collectors.toList());
        System.out.println(newList);

        List<Integer> list = newList.stream().distinct().toList();
        System.out.println(list);

        Collections.sort(persons, new AgeComparator());
      ;
        System.out.println(persons);





    }

    public static boolean isPrime(int number) {
        if (number <= 1) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(number); i++) {
            if (number % i == 0) {
                return false;
            }
        }
        return true;
    }




    static class Person  {
        String name;
        int age;


        @Override
        public String toString() {
            return "Person{" +
                    "name='" + name + '\'' +
                    ", age=" + age +
                    '}';
        }

        public Person(String name, int age) {
            this.name = name;
            this.age = age;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public int getAge() {
            return age;
        }

        public void setAge(int age) {
            this.age = age;
        }
    }


    static class AgeComparator implements Comparator<Person> {

        @Override
        public int compare(Person o1, Person o2) {
            return o1.getName().compareTo(o2.getName());
        }
    }

}

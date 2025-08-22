package org.example.Day1.customexceptions;

import java.util.*;
import java.util.stream.Collectors;

public class Java8Streams {

    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(10,8,7,6,5,4);
        //partition numbers into two groups

        Map<Boolean, List<Integer>> list  = numbers.stream().collect(Collectors.groupingBy((num) -> num%2 == 0, Collectors.toList()));
        System.out.println(list);

        //find second largest number
        Optional<Integer> number = numbers.stream().sorted(Comparator.reverseOrder()).skip(1).findFirst();
        number.ifPresent(System.out::println);

        List<String> words = Arrays.asList("apple", "banana", "cherry", "date", "banana", "cinnamon");
        Optional<String>  longestString = words.stream().max(Comparator.comparingInt(String::length));

        //grouping by first letter
        Map<Character, List<String>> list0fwords = words.stream().distinct().collect(Collectors.groupingBy((word) -> word.charAt(0)));
        System.out.println(list0fwords);

    }
}

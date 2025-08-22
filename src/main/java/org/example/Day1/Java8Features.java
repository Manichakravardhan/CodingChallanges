package org.example.Day1;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Java8Features {

    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        list.add(12);
        list.add(45);
        list.add(78);
        list.add(20);
        List<Integer> listofInt = list.stream().filter(num -> num % 10 == 0).collect(Collectors.toList());
        System.out.println(listofInt);

        List<String> listStrings = list.stream().map(num -> String.valueOf(num)).filter(value -> value.startsWith("1")).collect(Collectors.toList());
        System.out.println(listStrings);



    }
}

package org.example.Day1;

import java.io.FileReader;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Arrays;
import java.util.concurrent.Executor;
import java.util.function.Consumer;
import java.util.stream.Stream;

public class Problem1 {

    public static void main(String[] args) {

            Consumer<String> consumer = message -> System.out.println(message);
            consumer.accept("This is consumer functional interface");
            System.out.println(consumer);
            String[] list = new String[]{"12", "abc", "43"};
            Arrays.stream(list).mapToInt(character -> {
                try{
                    return Integer.parseInt(character);
                } catch (NumberFormatException numberFormatException) {
                    throw new RuntimeException("Error parsing");
                }
            }).forEach(number -> System.out.println(number));





       /* Stream.of("A", "B ").filter(s -> {
            return s.equals("B ");
        }).findFirst().ifPresent(s -> {
            System.out.println(s.toLowerCase());
        });*/




    }
}





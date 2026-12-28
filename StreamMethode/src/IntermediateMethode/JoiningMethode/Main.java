package IntermediateMethode.JoiningMethode;

import java.util.*;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(
                2, 3, 4, 5, 6, 7, 8, 9, 10
        );

        // Join without delimiter
        String result1 = numbers.stream()
                .map(String::valueOf)
                .collect(Collectors.joining());

        System.out.println("Without Delimiter: " + result1);


        // Join with comma
        String result2 = numbers.stream()
                .map(String::valueOf)
                .collect(Collectors.joining(", "));

        System.out.println("With Comma: " + result2);


        // Join with prefix and suffix
        String result3 = numbers.stream()
                .map(String::valueOf)
                .collect(Collectors.joining(", ", "[", "]"));

        System.out.println("With Prefix and Suffix: " + result3);


        // Join only even numbers
        String result4 = numbers.stream()
                .filter(num -> num % 2 == 0)
                .map(String::valueOf)
                .collect(Collectors.joining(", "));

        System.out.println("Even Numbers: " + result4);


        // Join squares of numbers
        String result5 = numbers.stream()
                .map(num -> String.valueOf(num * num))
                .collect(Collectors.joining(" | "));

        System.out.println("Squares: " + result5);
    }
}
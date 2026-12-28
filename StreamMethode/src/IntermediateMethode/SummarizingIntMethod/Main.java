package IntermediateMethode.SummarizingIntMethod;


import java.util.*;
import java.util.stream.Collectors;
import java.util.IntSummaryStatistics;

public class Main {

    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(
                12, 25, 35, 48, 50, 65, 72, 90
        );

        // Calculate all statistics
        IntSummaryStatistics statistics = numbers.stream()
                .collect(Collectors.summarizingInt(Integer::intValue));

        System.out.println("Count: " + statistics.getCount());
        System.out.println("Sum: " + statistics.getSum());
        System.out.println("Minimum: " + statistics.getMin());
        System.out.println("Maximum: " + statistics.getMax());
        System.out.println("Average: " + statistics.getAverage());


        // Statistics of even numbers
        IntSummaryStatistics evenStatistics = numbers.stream()
                .filter(num -> num % 2 == 0)
                .collect(Collectors.summarizingInt(Integer::intValue));

        System.out.println("\nEven Numbers Statistics:");
        System.out.println("Count: " + evenStatistics.getCount());
        System.out.println("Sum: " + evenStatistics.getSum());
        System.out.println("Average: " + evenStatistics.getAverage());
    }
}
package IntermediateMethode.PartitioMethode;

import IntermediateMethode.GroupByMethode.Employee;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[]args){
        List<Employee> employees = Arrays.asList(
                new Employee(1, "Amit", "IT", 60000, 25),
                new Employee(2, "Rahul", "HR", 40000, 28),
                new Employee(3, "Sameer", "IT", 80000, 24),
                new Employee(4, "Priya", "Finance", 50000, 26),
                new Employee(5, "Ravi", "HR", 45000, 30),
                new Employee(6, "Neha", "Finance", 70000, 27),
                new Employee(7, "Vikas", "IT", 90000, 29),
                new Employee(8, "Anjali", "HR", 55000, 23)
        );
        System.out.println("Count how many employees earn more than 50,000 and how many earn 50,000 or less.");
        employees.stream().collect(Collectors.partitioningBy(
                employee ->
                        employee.getSalary()>50000,Collectors.counting())).
                forEach((key,value)->
                        System.out.println(key+":"+value));

        //Find the average salary of employees in both groups.

        System.out.println("Find the average salary of employees in both groups.");
        employees.stream().collect(Collectors.partitioningBy(
                employee -> employee.getSalary()>50000,
                Collectors.averagingInt(Employee::getSalary))).forEach(
                        (key,value)-> System.out.println("average "+key+":"+value));

        //Find the highest-paid employee in each group.
        System.out.println("Find the highest-paid employee in each group.");
        employees.stream().collect(
                Collectors.partitioningBy(employee -> employee.getSalary()>50000,
                        Collectors.maxBy(Comparator.comparing(Employee::getSalary)))).
                forEach((key,value)->
                        System.out.println("max Salary "+key+":"+value));

        //Find the lowest-paid employee in each group.
        System.out.println("Find the lowest-paid employee in each group.");
        employees.stream().collect(Collectors.partitioningBy(emp->emp.getSalary()>50000,
                Collectors.collectingAndThen(
                        Collectors.minBy(Comparator.comparing(Employee::getSalary)),
                        emp->emp.get().getSalary()
                ))).forEach((key,value)-> System.out.println("min salary "+key+":"+value));

        //Partition employees based on age >= 27.

        System.out.println("Partition employees based on age >= 27.");
        employees.stream().collect(Collectors.partitioningBy(
                emp->emp.getAge()>=27)).forEach(
                        (key,value)-> System.out.println(key+":"+value));

        //Partition employees based on whether their department is IT.
        System.out.println("Partition employees based on whether their department is IT.");
        employees.stream().collect(Collectors.partitioningBy(
                emp->emp.getDepartment().equalsIgnoreCase("IT")
        )).forEach((key,value)-> System.out.println(key+":"+value));

        //Return only employee names in both salary groups using mapping().
        System.out.println("Return only employee names in both salary groups using mapping().");
        employees.stream().collect(Collectors.partitioningBy(
                employee -> employee.getSalary()>50000,
              Collectors.mapping(Employee::getName,Collectors.toList())
        )).forEach((key,value)-> System.out.println(key+":"+value));

    }
}

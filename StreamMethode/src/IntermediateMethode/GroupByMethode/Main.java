package IntermediateMethode.GroupByMethode;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[]args) {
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
        //Group all employees based on their department.
        System.out.println("Group all employees based on their department.");

        Map<String, List<Employee>> departmentGroup = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment));
        System.out.println(departmentGroup);
        System.out.println();
        //Calculate average salary by department

        System.out.println("Calculate average salary by department");

        Map<String, Double> groupByAvgOfDepart = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment,
                        Collectors.averagingDouble(Employee::getSalary)));
        System.out.println("Average Salary perDepartment :" + groupByAvgOfDepart);
        System.out.println();

        //Calculate total salary by department
        System.out.println("Calculate total salary by department");
        Map<String, Integer> totalSalaryPerDept = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment
                        , Collectors.summingInt(Employee::getSalary)));
        System.out.println("total salary perDepartment: " + totalSalaryPerDept);
        System.out.println();

        //Find highest-paid employee in each department
        System.out.println("Find highest-paid employee in each department");
        Map<String, Integer> maxSalPerDept = employees.stream().collect(
                Collectors.groupingBy(Employee::getDepartment,
                        Collectors.collectingAndThen(
                                Collectors.maxBy(Comparator.comparing(Employee::getSalary)),
                                emp -> emp.get().getSalary()
                        )
                )
        );
        System.out.println("highestSalary in each department: " + maxSalPerDept);

        //Find lowest-paid employee in each department
        System.out.println("Find lowest-paid employee in each department?");

        employees.stream().collect(
                Collectors.groupingBy(Employee::getDepartment,
                        Collectors.collectingAndThen(
                                Collectors.minBy(Comparator.comparingDouble(Employee::getSalary)),
                                emp -> emp.get().getSalary()
                        )))
                .forEach((key,value)-> System.out.println("lowest salary in "+key+":"+value));
        System.out.println();

        //Group employees by age ?

        System.out.println("Group employees by age ?");

        employees.stream().collect(Collectors.groupingBy(Employee::getAge))
                .forEach((
                        key,value)
                        -> System.out.println("people in age "+ key+":"+value));

        System.out.println();

        //Group employees by department and find employees earning more than 50,000

        System.out.println("Group employees by department and find employees earning more than 50,000");

        employees.stream().collect(Collectors.groupingBy(Employee::getDepartment,
                Collectors.filtering(s->s.getSalary()>50000,Collectors.toList()))).
                forEach((key,value)-> System.out.println("more than 50000 "+key+" :"+value));
    }

}

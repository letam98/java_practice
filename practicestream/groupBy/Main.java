package practicestream.groupBy;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
                new Employee("Ketan", "IT", 50000),
                new Employee("Rahul", "HR", 30000),
                new Employee("Amit", "IT", 60000),
                new Employee("Sneha", "Finance", 40000),
                new Employee("Priya", "HR", 35000)
        );

        Map<String, Long> deparment=   employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment,Collectors.counting()));

        System.out.println(deparment);

        Map<String, List<Employee>> result =
                employees.stream()
                        .collect(Collectors.groupingBy(Employee::getDepartment));
       result.forEach((dep,empList) -> System.out.println(dep + " -> " +empList));

        Map<String, List<Employee>> result1 =
                employees.stream()
                        .collect(Collectors.groupingBy(Employee::getDepartment));
                        result1.entrySet()
                        .stream()
                        .forEach( x -> System.out.println("key is :" +x.getKey() + "and value is "+x.getValue()));




    }
}

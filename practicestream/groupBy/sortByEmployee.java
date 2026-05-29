package practicestream.groupBy;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class sortByEmployee {
    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
                new Employee("Ketan", "IT", 22),
                new Employee("Rahul", "HR", 23),
                new Employee("madam", "IT", 24),
                new Employee("Sneha", "Finance", 12),
                new Employee("Priya", "HR", 11)
        );

   employees.stream()
                .sorted(Comparator.comparing(Employee::getSalary))
           .forEach(System.out::println);

       List<Employee> data = employees.stream()
                .sorted(Comparator.comparing(Employee::getSalary))
                .toList();

        System.out.println(data);


        System.out.println("Highest employee in the list");
       Employee highestPaid = employees.stream()
                .max(Comparator.comparing(Employee::getSalary))
                        .orElse(null);
        System.out.println(highestPaid);

        System.out.println("Lowest employee in the list");
        Employee lowestPaid = employees.stream()
                .min(Comparator.comparing(Employee::getSalary))
                .orElse(null);
        System.out.println("lowest employee :" +lowestPaid);


        System.out.println("Average of String");
        Double avearage = employees.stream()
                .mapToDouble(Employee::getSalary)
                .average()
                .orElse(0);

        System.out.println(avearage);

        System.out.println("find longest string in the list");
      String nameMax =  employees.stream()
              .map(Employee::getName)
              .max(Comparator.comparingInt(String::length))
              .orElse(null);
        System.out.println(nameMax);


        System.out.println("find shortest string in the list");
        String shortest =  employees.stream()
                .map(Employee::getName)
                .min(Comparator.comparingInt(String::length))
                .orElse(null);
        System.out.println(shortest);

      List<Employee> palindrom =  employees.stream()
                .filter(x->x.getName().equals(new StringBuilder(x.getName()).reverse().toString()))
                .toList();

        System.out.println(palindrom);

        System.out.println("reverse each string using list");
      List<String> data1 =  employees.stream()
                .map( x -> new StringBuilder(x.getName()).reverse().toString())
                .collect(Collectors.toList());

        System.out.println(data1);

        System.out.println("find total salary of all employee");
        Double salary =employees.stream()
                .mapToDouble(Employee::getSalary)
                .sum();

        System.out.println(salary);

        System.out.println("partition divide into two array even odd");

   Map<Boolean,List<Employee>> all =   employees.stream()
            .collect(Collectors.partitioningBy(x ->x.getSalary()%2 == 0));


        System.out.println(all);

        List<Employee> allData = employees.stream()
                .collect(Collectors.partitioningBy(e -> e.getSalary() % 2 == 0))
                .values()               // Collection<List<Employee>>
                .stream()
                .flatMap(list -> list.stream())   // flatten List:: stream
                .toList();

        System.out.println(allData);


    }
}

package practicestream.groupBy;

import java.util.*;
import java.util.stream.Collectors;

public class AdvancedProg {
    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
                new Employee("Ketan", "IT", 50000),
                new Employee("Rahul", "HR", 30000),
                new Employee("Amit", "IT", 60000),
                new Employee("Sneha", "Finance", 40000),
                new Employee("Priya", "HR", 35000),
                new Employee("Anita", "Finance", 55000),
                new Employee("Vikas", "IT", 70000),
                new Employee("Rohit", "Sales", 45000),
                new Employee("Neha", "Sales", 38000),
                new Employee("Pooja", "HR", 42000),
                new Employee("Arjun", "IT", 65000),
                new Employee("Kiran", "Finance", 47000),
                new Employee("Deepak", "Sales", 52000)

        );

        System.out.println("n th highsest salary");
int n=2;
     Employee e =   employees.stream()
                     .sorted(Comparator.comparing(Employee::getSalary).reversed())
             .skip(n-1)
             .findFirst()
             .get();
        System.out.println(e);

        System.out.println("Group employees by Department");
       Map<String,Employee> highestdepsal = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment,Collectors.collectingAndThen(Collectors.maxBy(Comparator.comparing(Employee::getSalary)), Optional::get)));
highestdepsal.forEach((dep,deplist) -> System.out.println(dep+ " ---> : "+deplist));

        System.out.println("Top 3 highest number in list");

     List<Employee> data =   employees.stream()
                .sorted(Comparator.comparing(Employee::getSalary).reversed())
                .limit(3)
                .collect(Collectors.toList());

        System.out.println(data);


        System.out.println("emp salary greater thana avg salary");
      double averageSalary =  employees.stream().mapToDouble(Employee::getSalary).average().orElse(0);
        System.out.println(averageSalary);

      List<Employee> emp =  employees.stream().filter(emp1 ->emp1.getSalary() > averageSalary).toList();
        System.out.println(emp);

        System.out.println("find kth smallest element in the list");
      Employee  e1 =  employees.stream().min(Comparator.comparing(Employee::getSalary)).get();
        System.out.println(e1);

    }
}

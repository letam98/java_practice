package practicestream.groupBy.advanced;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Employee1Main {
    public static void main(String[] args) {
        List<Employee1> employee1s = Arrays.asList(
                new Employee1("Ketan", "IT", 50000, "Male"),
                new Employee1("Rahul", "HR", 30000, "Male"),
                new Employee1("Amit", "IT", 60000, "Male"),
                new Employee1("Sneha", "Finance", 40000, "Female"),
                new Employee1("Priya", "HR", 35000, "Female"),
                new Employee1("Anita", "Finance", 55000, "Female"),
                new Employee1("Vikas", "IT", 70000, "Male"),
                new Employee1("Rohit", "Sales", 45000, "Male"),
                new Employee1("Neha", "Sales", 38000, "Female"),
                new Employee1("Pooja", "HR", 42000, "Female"),
                new Employee1("Arjun", "IT", 65000, "Male"),
                new Employee1("Kiran", "Finance", 47000, "Female"),
                new Employee1("Deepak", "Sales", 52000, "Male")
        );

        long total=employee1s.size();
        System.out.println("calculate percentage of male and female");
    Map<String,Long> count = employee1s.stream()
                .collect(Collectors.groupingBy(Employee1::getGender,Collectors.counting()));

    count.forEach((gender,counting) -> System.out.println(gender + " --> " + (counting * 100 /total) + "%"));


        System.out.println("maximum department");
      String max =  employee1s.stream()
                .collect(Collectors.groupingBy(Employee1::getDepartment,Collectors.counting()))
                .entrySet()
                .stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse(null);
        System.out.println(max);
    }
}

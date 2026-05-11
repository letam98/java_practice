package programs;

import java.util.*;
import java.util.stream.Collectors;

public class SecondHighestandMAxage {
    public static void main(String[] args) {
        List<Employee> list=new ArrayList<>();
        list.add(new Employee(34,"ketan", 673636L));
        list.add(new Employee(67,"manoj", 8377373L));
        list.add(new Employee(68,"kiran", 63512L));
        list.add(new Employee(68,"sangam", 62721L));


      Long secondHighest =  list.stream()
                .map(Employee::getSalary)
                .distinct()
                .sorted(Comparator.comparing(Long::longValue).reversed())
//              .sorted((Long a, Long b) -> Long.compare(b, a))
              .skip(1)
                .findFirst()
              .orElseThrow();

      List<Employee>  collect=list.stream()
                        .filter(e->e.getSalary().equals(secondHighest))
                                .collect(Collectors.toList());

        System.out.println(collect);


      Long maxAge =  list.stream()
                .mapToLong(Employee::getAge)
                .max()
              .getAsLong();

        System.out.println(maxAge);

     List<Employee> data =   list.stream()
                .filter(x->x.getAge() == maxAge)
                .collect(Collectors.toList());

       System.out.println(data);




    }
}

package programs;

import java.util.*;
import java.util.stream.Collectors;

public class DuplicateElementDeleteion {
    public static void main(String[] args) {
        List<Integer> numbers= Arrays.asList(1,2,34,4,5,1,2,8,3,3,4,11,11);

      Map<Integer,Long> data=  numbers.stream()
                .collect(Collectors.groupingBy(x->x,Collectors.counting()));
        System.out.println(data);

    List<Integer> duplicate =    numbers.stream()
                .collect(Collectors.groupingBy(x->x,Collectors.counting()))
                .entrySet()
                .stream()
                .filter(x -> x.getValue() > 1)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
        System.out.println("order not maintained :" +duplicate);

        List<Integer> ordermaintainduplicate =    numbers.stream()
                .collect(Collectors.groupingBy(x->x,LinkedHashMap::new, Collectors.counting()))
                .entrySet()
                .stream()
                .filter(x -> x.getValue() > 1)
                .map(Map.Entry::getKey)
                .toList();
        System.out.println("order  maintained :" +ordermaintainduplicate);

        HashSet<Integer> hs=new HashSet<>();
      Set<Integer> set = numbers.stream()
                .filter(x-> !hs.add(x))
                .collect(Collectors.toSet());

        System.out.println("duplicate element using set : " +set);

    }
}

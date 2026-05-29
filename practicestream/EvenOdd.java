package practicestream;

import java.util.*;
import java.util.stream.Collectors;

public class EvenOdd {
    public static void main(String[] args) {
        List<Integer> list= Arrays.asList(12,3,23,19,76,45,22,22,45);
 List<String> list1 =  list.stream()
                .filter(x -> x% 2 == 0)
                 .map(String::valueOf)
                .collect(Collectors.toList());

        System.out.println(list1);
        System.out.println("odd array is");
        List<Integer> odd =  list.stream()
                .filter(x -> x% 2 != 0)
                .map(x -> x )
                .collect(Collectors.toList());
        System.out.println(odd);

      long count1=list.stream().count();
        System.out.println(count1);

        System.out.println("maximum number from list");
       int max = list.stream().mapToInt(Integer::intValue).max().orElse(0);
        System.out.println(max);

        System.out.println("minmim number from list");
        int min = list.stream().mapToInt(Integer::intValue).min().orElse(0);
        System.out.println("minimum number is : "+min);

        System.out.println("sort list using ascending order .....");

      List<Integer> listsorted =  list.stream().sorted().toList();
        System.out.println(listsorted);


        System.out.println("sort list using descending order .....");

        List<Integer> descendingsort =  list.stream().sorted(Comparator.reverseOrder()).toList();
        System.out.println(descendingsort);

        System.out.println("remove duplicate element from list");
      List<Integer> unique =  list.stream().distinct().toList();
        System.out.println(unique);


    }
}

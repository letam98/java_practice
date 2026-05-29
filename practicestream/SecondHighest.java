package practicestream;

import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;

public class SecondHighest {
    public static void main(String[] args) {
        List<Integer>  list= Arrays.asList(11,33,55,67,88,88,101);
        System.out.println("second highest number");
     int secondHighest =   list.stream()
                .distinct()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst()
                .get();

        System.out.println(secondHighest);

        System.out.println("second lowest number");
        int secondLowest =   list.stream()
                .distinct()
                .sorted()
                .skip(1)
                .findFirst()
                .get();

        System.out.println(secondLowest);

        System.out.println("duplicate element in list");
        HashSet<Integer> set=new HashSet<>();
      List<Integer> data =  list.stream()
                .filter(x -> !set.add(x))
                .toList();

        System.out.println(data);
    }
}

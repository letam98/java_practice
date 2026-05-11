package programs;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class secondlargest {
    public static void main(String[] args) {
        List<Integer> data = Arrays.asList(22,45,23,122,2455,34444);
      Integer details =  data.stream()
                .distinct()
                .sorted(Comparator.comparing(Integer::intValue).reversed())
              .skip(1)
              .findFirst()
              .orElseThrow(() -> new IllegalArgumentException("data is not found"));
        System.out.println("second largest : "+details);


    Long sum =  data.stream().mapToLong(Integer::longValue).sum();
        System.out.println("sum of element : "+sum);

    int sumrd =    data.stream().reduce(0,(a,b) -> a+b);
        System.out.println(sumrd);

List<Integer> kk = data.stream().collect(Collectors.partitioningBy(x -> String.valueOf(x).contains("2")))
                .values()
                .stream()
                .flatMap(x->x.stream())
                 .collect(Collectors.toList());
       System.out.println(kk);


    }
}

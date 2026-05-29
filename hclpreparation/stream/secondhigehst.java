package hclpreparation.stream;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class secondhigehst {
    public static void main(String[] args) {
        List<Integer> arr=List.of(12,44,344,21,221,89,12);

        int n=2;
        Integer data =arr.stream()
                .sorted(Comparator.comparingDouble(Integer::doubleValue).reversed())
                .skip(n-1)
                .findFirst()
                .get();

//                .collect(Collectors.toList());
        System.out.println(data);

     Integer max =   arr.stream().reduce(0,Integer::max);
        System.out.println(max);


      List<Integer> num=  arr.stream().filter(x-> arr.indexOf(x) != arr.lastIndexOf(x))
              .distinct()
              .collect(Collectors.toList());
        System.out.println(num);
    }
}

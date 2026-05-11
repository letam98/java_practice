package programs;

import java.util.Arrays;
import java.util.List;

public class ReduceMethod {
    public static void main(String[] args) {
        List<Integer> list= Arrays.asList(1,3,4,5);

        int sum=list.stream().reduce(0,(a,b) -> a+b);
        System.out.println(sum);

        Long multiply = Long.valueOf(list.stream().reduce(1,(a, b) -> a*b));
        System.out.println(multiply);

        int sumFunc =  list.stream().mapToInt(Integer::intValue).sum();
        System.out.println(sumFunc);

        int max = list.stream().mapToInt(Integer::intValue).max().getAsInt();
        System.out.println(max);

        int maxreduce = list.stream().reduce(Integer.MIN_VALUE,(a,b) -> a > b ? a:b);
        System.out.println(maxreduce);

        int min = list.stream().mapToInt(Integer::intValue).min().getAsInt();
        System.out.println(min);

        int minreduce = list.stream().reduce(Integer.MAX_VALUE,(a,b) -> a < b ? a:b);
        System.out.println(minreduce);




    }
}

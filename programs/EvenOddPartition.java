package programs;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class EvenOddPartition {
    public static void main(String[] args) {
        List<Integer> data= Arrays.asList(23,34,23,12,13,79);
       Map<Boolean,List<Integer>> numbers = data.stream().collect(Collectors.partitioningBy(x -> x %  2 == 0));
        System.out.println(numbers);

        System.out.println("Even numbers :"+numbers.get(true));
        System.out.println("Odd numbers :"+numbers.get(false));

    }
}

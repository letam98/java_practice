package programs;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FlatMap {
    public static void main(String[] args) {
        List<List<Integer>> map= Arrays.asList(List.of(1234),List.of(746,23,34));

        //array.list or List.of

      List<Integer> join =  map.stream()
                .flatMap(x->x.stream())
                .collect(Collectors.toList());

        System.out.println(join);
    }
}

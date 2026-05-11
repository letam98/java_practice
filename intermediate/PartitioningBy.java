package intermediate;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class PartitioningBy {
    public static void main(String[] args) {
        List<Integer> list= Arrays.asList(12,32,21,45,0,0,0);

      Map<Boolean, List<Integer>> data =  list.stream().collect(Collectors.partitioningBy(x->x != 0));

        System.out.println(data);

        List<Integer> data1 =  list.stream().collect(Collectors.partitioningBy(x->x != 0))
                .values()
                .stream()
                .flatMap(Collection::stream)
                .collect(Collectors.toList());

        System.out.println(data1);
    }
}

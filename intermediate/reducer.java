package intermediate;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class reducer {
    public static void main(String[] args) {
        List<Integer> list =new ArrayList<>(Arrays.asList(12,47,23,21,24));

//       Optional<Integer> sum = list.stream().reduce((a, b) -> a+b);
        int sum = list.stream().reduce(0,Integer::sum);

        System.out.println(sum);

        int max = list.stream().reduce(0,Integer::max);
        System.out.println(max);

      boolean check =  list.stream().anyMatch(x->x%2 == 0);
        System.out.println(check);

        boolean checkall =  list.stream().allMatch(x->x%2 == 0);
        System.out.println(checkall);





    }
}

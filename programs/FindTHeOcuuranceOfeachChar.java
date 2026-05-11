package programs;

import java.util.Map;
import java.util.stream.Collectors;

public class FindTHeOcuuranceOfeachChar {
    public static void main(String[] args) {
        String name="ketan kanoje";
       Map<Character, Long> count = name.chars().mapToObj(ch -> (char) ch)
                 .collect(Collectors.groupingBy(x->x,Collectors.counting()));

        System.out.println(count);

    }
}

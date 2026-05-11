package intermediate;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class exampl1 {
    public static void main(String[] args) {
        List<String> out= Arrays.asList("ketan","kanoje","sapatpali","harsul","ketan","kiran");
        List<String> res =out.stream().filter(x -> x.startsWith("k"))
                .map(String::toUpperCase)
                .sorted()
                .distinct()   //kanoje ketan kiran
                .skip(1)
                .collect(Collectors.toList());

        System.out.println(res);
    }
}

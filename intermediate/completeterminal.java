package intermediate;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class completeterminal {
    public static void main(String[] args) {
        List<String> list= Arrays.asList("ketan","ajay","anmol","suraj","ajay");

     Set<String> data =   list.stream()
                .filter(x->x.startsWith("a"))
                .map(String::toUpperCase)
                .collect(Collectors.toSet());

        System.out.println(data);
    }
}

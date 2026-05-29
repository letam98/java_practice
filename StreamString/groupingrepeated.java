package StreamString;

import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;

public class groupingrepeated {
    public static void main(String[] args) {
        String name="ketan ashok kanoje";
      Map<String,Long> data = Arrays.stream(name.split(""))
        .collect(Collectors.groupingBy(x->x, Collectors.counting()));

                data.entrySet()
                        .stream()
                        .filter( data1 ->data1.getValue() >=1)
                        .forEach(System.out::println);

    }

}

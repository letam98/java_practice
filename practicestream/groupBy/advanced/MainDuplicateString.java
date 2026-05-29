package practicestream.groupBy.advanced;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class MainDuplicateString {
    public static void main(String[] args) {
        String data="ketan ashok kanoje from ketan is sapatapali india ketan india";

   List<String> dup =     Arrays.stream(data.split(" "))
                .collect(Collectors.groupingBy(x->x,Collectors.counting()))
                .entrySet()
                .stream()
                .filter(x -> x.getValue() > 1)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());

        System.out.println(dup);

        System.out.println("find first non repeating character");
    String s =    Arrays.stream(data.split(" "))
                .filter(x->x.indexOf(data) == x.lastIndexOf(data))
                .findFirst()
                .get();

        System.out.println(s);
    }
}

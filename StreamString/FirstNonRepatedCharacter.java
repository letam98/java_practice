package StreamString;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class FirstNonRepatedCharacter {
    public static void main(String[] args) {
        String str="ketan kanoje";

        String ch = Arrays.stream(str.split(""))
                .collect(Collectors.groupingBy(x->x, LinkedHashMap::new,Collectors.counting()))
                .entrySet()
                .stream()
                .filter(x ->x.getValue() == 1)
                .map(Map.Entry::getKey)
                .findFirst()
                .get();
        System.out.println(ch);

    }
}

package hclpreparation;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.stream.Collectors;

public class printnonrepeated {
    public static void main(String[] args) {
        String name="ketan kanoje";

    Character c=    name.chars()
                .mapToObj(ch ->(char) ch)
                .filter(x-> !x.equals(" "))
                .collect(Collectors.groupingBy(x->x, LinkedHashMap::new,Collectors.counting()))
                .entrySet()
                .stream()
                .filter(x->x.getValue() == 1)
                .findFirst()
                .get()
                .getKey();

       String s= Arrays.stream(name.split(""))
                        .filter(x-> !x.equalsIgnoreCase(" "))
                                .filter(x->name.indexOf(x) == name.lastIndexOf(x))
                                        .findFirst()
                                                .get();
        System.out.println(c);
        System.out.println(s);
    }
}

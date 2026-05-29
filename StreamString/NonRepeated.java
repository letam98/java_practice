package StreamString;


import java.util.Map;
import java.util.stream.Collectors;

public class NonRepeated {
    public static void main(String[] args) {
        String name="ketan ashok kanoje";
        Map<Character,Long> data =   name.chars()
                .mapToObj(ch ->(char) ch)
                .collect(Collectors.groupingBy(x->x, Collectors.counting()));

   Character word = data.entrySet()
                .stream()
                .filter( data1 ->data1.getValue() ==1)
                .map(Map.Entry::getKey)
                .findFirst()
                .get();

        System.out.println(word);

    }

}


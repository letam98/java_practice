package programs;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class FindFirstNonRepeatingCharacter {
    public static void main(String[] args) {
        String s="ketanke";

 Optional<Character> data = s.chars()
                .mapToObj(ch ->(char)ch)
                .collect(Collectors.groupingBy(x->x, LinkedHashMap::new,Collectors.counting()))
          .entrySet()
          .stream()
          .filter(e->e.getValue() == 1)
          .map(Map.Entry::getKey)
          .findFirst();

        System.out.println(data);

    }


}

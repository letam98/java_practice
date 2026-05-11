package programs;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class ComapringStringsortDec {
    public static void main(String[] args) {
        List<String> names =List.of("ketankkkk","ashok","kanoje");

      List<String> data =  names.stream()
                .distinct()
                .sorted(Comparator.comparing(String::length))
                .collect(Collectors.toList());

        System.out.println(data);

    }
}

package practicestream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FindNonRepeated {
    public static void main(String[] args) {
        String name="ketan kanoje";

        ///filter (x -> name.indexOf(k) == last.indexOF(x)

   String data=   Arrays.stream(name.split(""))
           .filter(x -> !x.equals(" "))
                .filter(x-> name.indexOf(x) == name.lastIndexOf(x))
                .collect(Collectors.joining());

        System.out.println(data);
    }
}

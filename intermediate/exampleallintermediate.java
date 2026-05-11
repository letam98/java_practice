package intermediate;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class exampleallintermediate {
    public static void main(String[] args) {
        List<String> names = new ArrayList<String>(Arrays.asList("ketan", "manoj", "shubhamjdjd", "mandar"));
//        List<String> names = Arrays.asList("ketan", "manoj", "shubham", "mandar");

        //1st way if collect then required to
    List<String> collected =    names.stream()
                .filter(x-> x.length() > 5)
                .map(String::toUpperCase)
                .collect(Collectors.toList());

        System.out.println(collected);

        //2nd way
        names.stream()
                .filter(x-> x.length() > 5)
                .map(String::toUpperCase)
                .forEach(System.out::println);

    }
}

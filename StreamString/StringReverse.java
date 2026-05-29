package StreamString;

import java.util.Arrays;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class StringReverse {
    public static void main(String[] args) {
        String rev="ketan ashok kanoje";

     String rev1 =   Arrays.stream(rev.split(""))
             .peek(System.out::println)
                .reduce("",(a,b) -> b+a);

        System.out.println(rev1);


      String data =  Stream.of(rev)
                .map(str -> new StringBuffer(str).reverse())
              .findFirst()
              .get()
              .toString();
        System.out.println(data);

       String rev12 = IntStream.range(0,rev.length())
               .peek(System.out::println)
                .mapToObj(i -> rev.charAt(rev.length() - 1 - i))
                .map(String::valueOf)
                .collect(Collectors.joining());

        System.out.println(rev12);

    }
}

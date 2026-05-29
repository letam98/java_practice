package practicestream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StringPrograms {

    public static void main(String[] args) {
        String name="ketan kanoje";
        System.out.println("convert to uppercase");
        //joining is use when join diffenet list in single line
      String data=  Arrays.stream(name.split(""))
              .peek(System.out::println)
                .map(String::toUpperCase)
              .peek(System.out::println)
                .collect(Collectors.joining());
        System.out.println(data);


        String toUpperCase="KETAN ASHOK KANOJE";



      String lowesecase =  Arrays.stream(toUpperCase.split(""))
                .map(String::toLowerCase)
                .collect(Collectors.joining());
        System.out.println(lowesecase);

        System.out.println("starting with A");
     List<String> startFirst =   Arrays.stream(toUpperCase.split(" "))
                .filter(x->x.startsWith("A"))
                .collect(Collectors.toList());
        System.out.println(startFirst);

        System.out.println("find first element from list");
     String firstElelemt =   Arrays.stream(toUpperCase.split(" "))
                .findFirst()
                .get();

        System.out.println(firstElelemt);

        String address ="my name is ketan ashok kanoje nashik maharatastra";

       String five = Arrays.stream(address.split(" "))
                .filter(x -> x.length() > 5)
                .collect(Collectors.joining(" "));

        System.out.println(five);

      String sepearateComa =  Arrays.stream(address.split(" "))
                .collect(Collectors.joining(","));

        System.out.println(sepearateComa);



    }
}

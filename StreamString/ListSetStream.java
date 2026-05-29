package StreamString;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.stream.Stream;

public class ListSetStream {
    public static void main(String[] args) {
        List<String> listStream= Arrays.asList("Mango","Apple","Banana","Mango","Guava");
       Stream<String> listdata = listStream.stream();
       listdata.forEach(System.out::println);

        System.out.println("-----HASHSET VALUES--------");
        HashSet<String> listset=new HashSet<>(listStream);
        Stream<String> hs=listset.stream();
      hs.forEach(System.out::println);


      HashMap<String,Integer> hp=new HashMap<>();
      hp.put("Kerala",23);
      hp.put("Maharastra",34);
      hp.put("Surat",26);
      hp.put("Kerala",65);

        System.out.println("-----KEYSET MAP---------------");
    Stream<String> keySet =  hp.keySet().stream();
    keySet.forEach(System.out::println);

        System.out.println("-----KEYVALUES MAP---------------");

        Stream<Integer> integerStream =hp.values().stream();
    integerStream.forEach(System.out::println);

    }
}

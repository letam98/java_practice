package StreamString;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class CountDuplicate {
    public static void main(String[] args) {
        String str="ketan kanoje";
     List<Map.Entry<String,Long>> data =  Arrays.stream(str.split(""))
               .collect(Collectors.groupingBy(x ->x ,Collectors.counting()))
               .entrySet()
               .stream()
               .filter(x ->x.getValue() > 1)
               .collect(Collectors.toList());
        System.out.println(data);


        String name="ketan ashok kanoje";

     List<Map.Entry<String, Long>> count =  Arrays.stream(name.split(""))
             .filter(ch -> !ch.equals(" "))
                .collect(Collectors.groupingBy(x->x,Collectors.counting()))
             .entrySet()
                     .stream()
                             .filter(x->x.getValue() >=1)
                                     .collect(Collectors.toList());
        System.out.println(count);














    }

}

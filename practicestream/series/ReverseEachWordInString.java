package practicestream.series;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class ReverseEachWordInString {
    public static void main(String[] args) {
        String name="ketan ashok kanoje";

        String[] data =name.split(" ");
         String res="";
        for (String word:data
             ) {
            String rev="";
            for (int i=word.length()-1;i>=0;i--)
            {
                rev=rev + word.charAt(i);
            }
            res =res +rev + " ";
        }
        System.out.println(res);

      String dat =  Arrays.stream(name.split(""))
              .reduce("",(a,b) -> b+a).toString();
        System.out.println(dat);


     String rev = Arrays.stream(name.split(" "))
                .map(x-> new StringBuffer(x).reverse()).collect(Collectors.joining(" "));

        System.out.println(rev);
    }
}

package practicestream.series;

import java.util.Arrays;
import java.util.Comparator;

public class FindLongestWordSentance {
    public static void main(String[] args) {
        String s="ketan ashok kanoje sapatpali";

        String[] ch=s.split(" ");
        System.out.println(ch);
        int max =0;
        String detal="";

        for(String data:ch)
        {
            int len=data.length();


            if(len > max)
            {
                max=len;
                detal=data;

            }
        }
        System.out.println(detal +"--> " +max);

        System.out.println("second way");
       String len = Arrays.stream(s.split(" "))
                .max(Comparator.comparing(String::length))
               .map(x-> x + "  :" +x.length())
                .orElse(null);

        System.out.println(len);
    }
}

package practicestream.series;

import java.util.Arrays;

public class reversestringwithoutmethod {
    public static void main(String[] args) {
        String s="ketan ashok kanoje";
        String res = "";
       String data = s.trim();

        for(int i=data.length()-1;i>=0;i--)
        {
            res = res + data.charAt(i);
        }

        System.out.println(res);

        System.out.println("reverse string using stream api");

      String return1 =  Arrays.stream(s.split(""))
                .reduce("",(a,b) -> b+a);

        System.out.println("data :"+return1);
    }
}

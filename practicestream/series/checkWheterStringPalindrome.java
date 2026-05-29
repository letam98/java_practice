package practicestream.series;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class checkWheterStringPalindrome {
    public static void main(String[] args) {
        String name="abeoiwuwa";
        String rev="";

        for(int i = name.length()-1; i>=0; i--)
        {
            rev= rev + name.charAt(i);
        }

        if(name.equalsIgnoreCase(rev))
        {
            System.out.println("palindrom");
        }else{
            System.out.println("not palindrome");
        }


  long count =  Arrays.stream(name.split(""))
                .filter(x-> !"aeiou".contains(x))
              .map(x->x +" ")
            .peek(x-> System.out.print(" -> "+x))
            .count();
       System.out.println("consonant :" +count);

     Map<Object, List<String>> list =Arrays.stream(name.split(""))
               .collect(Collectors.groupingBy(x->"aeiou".contains(x),Collectors.toList()));
        System.out.println(list);



       long counting=0;
       long consonant=0;
       String vowel1="";
       String cons="";
        char ch = 0;
       for(int i=0;i<name.length();i++)
       {
            ch=name.charAt(i);
           if("aeiou".contains(String.valueOf(ch)))
           {
               vowel1 =vowel1+ch;
               counting++;

           } else  {
               cons=cons+ch;
               consonant++;
           }
       }

        System.out.println(vowel1+ " -->: "+counting  );
        System.out.println(cons+ "  ---> "+consonant);



    }
}

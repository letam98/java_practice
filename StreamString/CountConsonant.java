package StreamString;

import java.util.Arrays;

public class CountConsonant {
    public static void main(String[] args) {
        String str="Hello World";

      Long cons =  str.toLowerCase()
                .chars()
                .filter(ch -> ch >= 'a' && ch <='z')
                .filter(ch -> "aeiou".indexOf(ch) == -1)
                .count();

      /*ketan
       hello world => s.toLowercase()
       .chars()
       .filter(ch -> ch >=a && ch <='z'
       filter(ch -> aeiou.indexof(104) == -1


        */
        System.out.println(cons);


        Long cons1 = Arrays.stream(str.split("".toLowerCase()))
                .filter(data -> !data.equals(" "))
                .filter(ch -> !"aeiou".contains(ch))
                .count();

        System.out.println(cons1);



    }
}

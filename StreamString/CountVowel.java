package StreamString;

import java.util.Arrays;

public class CountVowel {
    public static void main(String[] args) {
        String str="Hello Programming";
        long count =str.toLowerCase()
                .chars()
                .filter(ch -> "aeiou".indexOf(ch) != -1)
                .count();
        System.out.println(count);



    Long cnt =    Arrays.stream(str.split(""))
                .filter(ch -> "aeiou".contains(ch))
                .count();

        System.out.println(cnt);
    }
}

package practicestream.series;

import java.util.HashSet;

public class FindDuplicateCharacterInString {

    public static void main(String[] args) {
        String name="ketan kanoje";

        HashSet<String> hs=new HashSet<>();



        for(char ch:name.toCharArray())
        {
           if(!hs.add(String.valueOf(ch)))
           {
               System.out.print("" +ch);
           }
        }
    }
}

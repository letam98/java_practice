package practicestream.series;

import java.util.Arrays;

public class Anagram {
    public static void main(String[] args) {
        String s1="ketan";
        String s2="nate1k";

        s1=s1.replace("","").toLowerCase();
        s2=s2.replace("","").toLowerCase();

        if(s1.length() != s2.length())
        {
            System.out.println("not anagram");
            return;
        }

        char[] arr1=s1.toCharArray();
        char[] arr2=s2.toCharArray();

        Arrays.sort(arr1);
        Arrays.sort(arr2);

        if(Arrays.equals(arr1,arr2))
        {
            System.out.println("anagram");
        }else{
            System.out.println("not anagram");
        }

    }
}

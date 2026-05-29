package practicestream.series;

import java.util.Arrays;

public class SortCharacterInAlhphabeatorder {
    public static void main(String[] args) {
        String name="ketan";

        System.out.println("First Way");

        char[] ch=name.toCharArray();
        Arrays.sort(ch);
        System.out.println(new String(ch));

        System.out.println("second way");

        for(int i=0;i<name.length();i++)
        {
            for (int j=0;j<name.length();j++)
            {
                if(ch[i] == ch[j] )
                {
                    char temp=ch[i];
                    ch[i]=ch[j];
                    ch[j]=temp;
                }
            }
        }

        System.out.println(new String(ch));

    }
}

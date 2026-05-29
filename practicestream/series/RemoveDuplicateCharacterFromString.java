package practicestream.series;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class RemoveDuplicateCharacterFromString {
    public static void main(String[] args) {
        String name="kalkik";  //ali
        String newdat="";
      for(int i=0;i<name.length();i++)
      {
          char ch=name.charAt(i);
          int cout=0;
          for(int j=0;j<name.length();j++)
          {
             if(ch == name.charAt(j))
             {
                 cout++;
             }
          }

          if(cout == 1)
          {
              newdat =newdat +ch;
          }
      }
        System.out.println(newdat);


        System.out.println("second way");

        Map<Character,Integer> hp=new LinkedHashMap<>();

        for (char ch: name.toCharArray()
             ) {
                hp.put(ch, hp.getOrDefault(ch,0)+1);
        }

        for(Map.Entry<Character,Integer> data: hp.entrySet())
        {
            if(data.getValue() == 1)
            {
                System.out.print("" +data.getKey());
            }
        }


        System.out.println("third way");

        String newResult ="";
        for(int i=0;i<name.length();i++)
        {

            char ch= name.charAt(i);

            if(name.indexOf(ch) == name.lastIndexOf(ch))
            {
                newResult =newResult + ch;
            }

        }

        System.out.println(newResult);

    }
}

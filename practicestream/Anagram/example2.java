package practicestream.Anagram;

import java.util.*;

public class example2 {
    public static void main(String[] args) {
        String[] str={"eat", "tea", "tan", "ate", "nat", "bat"};
        Map<String, List<String>> data=new HashMap<>();
      for(String s:str)
      {
          char[] p = s.toCharArray();
          Arrays.sort(p);
          String convertString=new String(p);

          data.computeIfAbsent(convertString,k->new ArrayList<>());
          data.get(convertString).add(s);
      }


        System.out.println(data);

    }
}

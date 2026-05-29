package practicestream.series.numeric;

import java.util.*;

public class AnagramList {
    public static void main(String[] args) {
        String[] str={"eat", "tea", "tan", "ate", "nat", "bat"};

        Map<String, List<String>> list=new HashMap<>();
        for (String data:str) {
            char[] ch=data.toCharArray();
//            System.out.println(ch);
            Arrays.sort(ch);
//            System.out.println(ch);

            String key=new String(ch);
            list.computeIfAbsent(key,k -> new ArrayList<>()).add(data);
//            list.get(key).add(data);


        }

            System.out.println(list.values());

    }




}

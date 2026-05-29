package hclpreparation;

import java.util.*;
import java.util.stream.Collectors;

public class SortMapValue {
    public static void main(String[] args) {
        Map<String, Integer> mp = new HashMap<>();

        mp.put("A", 20);
        mp.put("B", 40);
        mp.put("C", 15);
        mp.put("D", 60);
        mp.put("E", 10);
        mp.put("F", 90);
        mp.put("G", 25);
        mp.put("H", 35);
        mp.put("I", 50);
        mp.put("J", 5);
        mp.put("K", 70);
        mp.put("L", 45);
        mp.put("M", 30);

    Map<String,Integer> data =    mp.entrySet()
                .stream()
                .sorted(Map.Entry.comparingByValue())
                .collect(Collectors.toMap(Map.Entry::getKey,Map.Entry::getValue,
                        (e1,e2) ->e1, LinkedHashMap::new));

        System.out.println(data);

        List<Map.Entry<String,Integer>> normal=new ArrayList<>(mp.entrySet());

//        normal.sort((obj1,obj2) -> obj1.getValue().compareTo(obj2.getValue()));
        normal.sort(Map.Entry.comparingByValue());


        Map<String,Integer> newLhsmp=new LinkedHashMap<>();

        for(Map.Entry<String,Integer> entry:normal)
        {
            newLhsmp.put(entry.getKey(),entry.getValue());
        }

        System.out.println(newLhsmp);




    }
}

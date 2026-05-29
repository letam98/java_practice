package practicestream.series;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class CountOfOccurance {
    public static void main(String[] args) {
        String name="ketan kanoje";
        name=name.trim();


        Map<Character,Integer> countData=new LinkedHashMap<>();

        for(char ch:name.toCharArray())
        {
            if(ch == ' ')
            {
                continue;
            }

            countData.put(ch,countData.getOrDefault(ch,0)+1);
        }

        for(Map.Entry<Character,Integer> dt:countData.entrySet())
        {
            System.out.println(dt.getKey() +"-->" +dt.getValue());
        }


       Map<String,Long> data = Arrays.stream(name.split(""))
                .filter(x-> !x.equalsIgnoreCase(" "))
                .collect(Collectors.groupingBy(x->x,Collectors.counting()));

        System.out.println(data);


    }
}

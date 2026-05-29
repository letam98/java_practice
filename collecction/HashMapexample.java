package collecction;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

public class HashMapexample {
    public static void main(String[] args) {
        Map<Integer,String> data=new TreeMap<>();

        data.put(1,"ketan");
        data.put(67,"sandesh");
        data.put(3,"bhuvan");
        data.put(5,null);
        data.put(4,"bhuvi");
        data.put(7,null);
        data.put(4,"sandesh");






        data.entrySet().stream().forEach(System.out::println);
    }

    @Override
    public boolean equals(Object obj) {


        return super.equals(obj);
    }
}

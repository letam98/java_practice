package practicestream.map;

import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;

public class example1 {
    public static void main(String[] args) {

        HashMap<String, Emp> map = new LinkedHashMap<>();

        // Duplicate name (Ketan) → will replace old value
        map.put("1",new Emp("ketan","1"));
        map.put("1",new Emp("sandesh","2"));

        System.out.println(map);
        HashSet<Emp> emp=new HashSet<>();

        System.out.println("Below is Hashset example");
        emp.add(new Emp("ketan","1"));
        emp.add(new Emp("ketan","2"));
        emp.add(new Emp("kiran","2"));


        System.out.println(emp);

    }
}

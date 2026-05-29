package collecction;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class HashSetExample {
    public static void main(String[] args) {
        long start=System.currentTimeMillis();

        Set<Integer> data=new TreeSet<>();
        data.add(1);
        data.add(88);
        data.add(78);
        data.add(99);
        data.remove(12);


        data.stream().map(x->x +" ").forEach(System.out::println);

        long end=System.currentTimeMillis();

        long total =end - start;

        System.out.println("millisecond :"+total);
    }
}

package collecction;

import java.util.LinkedList;
import java.util.List;
import java.util.stream.Collectors;

public class Lnklist {
    public static void main(String[] args) {
        long start=System.currentTimeMillis();

        List<Integer> list=new LinkedList<>();

        list.add(25);
        list.add(90);
        list.addFirst(91);
        list.addLast(99);

        list.add(2,98);

        list.stream().map(x->x+ " ").forEach(System.out::println);

        long end=System.currentTimeMillis();

        long total =end - start;

        System.out.println("millisecond :"+total);
    }
}

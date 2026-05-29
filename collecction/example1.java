package collecction;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class example1 {
    public static void main(String[] args) {
        long start=System.currentTimeMillis();
//        List<Integer> list=new ArrayList<>();
//        list.add(12);
//        list.add(45);
//        list.add(90);
//
//        list.add(1,25);
//
//        list.add(1,3);
//
//        list.remove(2);
//
//
//        for (int data:list)
//        {
//            System.out.println(data+" ");
//        }
//

        List<Integer> list= Arrays.asList(12,34,65,34,89,76);

        System.out.println(list.get(0));
        long end=System.currentTimeMillis();

        long total =end - start;

        System.out.println("millisecond :"+total);


    }
}

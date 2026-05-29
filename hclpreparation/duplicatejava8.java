package hclpreparation;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.stream.Collectors;

public class duplicatejava8 {
    public static void main(String[] args) {
        List<Integer> d= Arrays.asList(2,1,4,2,3,4,5,6,5);
      List<String> dup =  d.stream()
                .collect(Collectors.groupingBy(x->x, Collectors.counting()))
                .entrySet()
                .stream()
                .filter(x->x.getValue() > 1)
              .map(x->x.getKey()+" ")
                .collect(Collectors.toList());
        System.out.println(dup);


        HashSet<Integer> hs=new HashSet<>();
       List<Integer> hs1 = d.stream().filter(n->!hs.add(n))
                .collect(Collectors.toList());

        System.out.println(hs1);

        for(int i=0;i<d.size();i++)
        {
            for(int j=i+1;j<d.size();j++)
            {
                if(d.get(i).equals(d.get(j)))
                {
                    System.out.print(" "+d.get(i));
                    break;
                }
            }
        }

    }
}

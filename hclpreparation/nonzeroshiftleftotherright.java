package hclpreparation;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class nonzeroshiftleftotherright {
    public static void main(String[] args) {
        List<Integer> list= Arrays.asList(1,0,-3,0,5,-2,0,8,0,-4);
       List<Integer> data = Stream.concat(list.stream().filter(x->x!=0),list.stream().filter(x->x==0)).collect(Collectors.toList());
        System.out.println(data);
   int cnt=0;
    List<Integer> newStore=new ArrayList<>();
        for (int d:list) {
              if(d != 0)
              {
                  newStore.add(d);
                  cnt++;
              }

        }
        for(int i=cnt;i<list.size();i++)
        {
            newStore.add(0);

        }
        System.out.println(newStore);
    }
}

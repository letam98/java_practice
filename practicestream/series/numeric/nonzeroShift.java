package practicestream.series.numeric;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class nonzeroShift {
    public static void main(String[] args) {
        int[] arr={2,0,8,7,0,5,0,4};
        int j=0;

        for (int i=0;i<arr.length;i++)
        {
            if (arr[i] != 0)
            {
                arr[j]=arr[i];
                j++;
            }
        }

        for (int i=j;i<arr.length;i++)
        {
            arr[i] =0;
        }
        System.out.println(Arrays.toString(arr));

List<Integer> data =  Arrays.stream(arr)
                .boxed()
                .collect(Collectors.partitioningBy(x->x==0,Collectors.toList()))
          .values()
          .stream()
          .flatMap(list -> list.stream())//List::stream
          .collect(Collectors.toList());

        System.out.println(data);
    }
}

package practicestream.series.numeric;

import java.util.HashSet;
import java.util.Set;

public class FindDuplicateInTheList {
    public static void main(String[] args) {
        int[] arr={1,24,43,2,32,32,23,24};

        for(int i=0;i<arr.length;i++)
        {
            for (int j=i+1;j<arr.length;j++)
            {
                if(arr[i] == arr[j])
                {
                    System.out.print(" " +arr[i]);
                }
            }
        }

        System.out.println("second way");
        Set<Integer> hs=new HashSet<>();

        for (int data:arr)
        {
            if (!hs.add(data))
            {
                System.out.print(" "+data);
            }
        }
    }
}

package practicestream.series.numeric;

import java.util.ArrayList;
import java.util.List;

public class FindPrimeNumberArray {
    public static void main(String[] args) {
        int[] arr= {23,44,34,29,67};

        List<Integer> data =primNumbers(arr);
        System.out.println(data);

    }

    private static List<Integer> primNumbers(int[] arr) {
        List<Integer> details=new ArrayList<>();


        for (int data:arr) {
            if(data <= 1)
            {
                return null;
            }
                boolean isPrime=true;
                for(int i=2;i<data/2 ;i++)
                {
                    if (data % i == 0)
                    {
                        isPrime=false;
                        break;
                    }
                }
                if (isPrime)
                {
                    details.add(data);
                }
            }

        return details;
    }
}

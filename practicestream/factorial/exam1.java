package practicestream.factorial;

import java.util.Arrays;
import java.util.stream.IntStream;

public class exam1 {
    public static void main(String[] args) {
        int num=5;

        int fact =1;

        for(int i=1;i<=num;i++)
        {
            fact =fact*i;
        }
        System.out.println(fact);

      int res =  IntStream.rangeClosed(1,num)
                .reduce(1,(a,b) -> a*b);

        System.out.println(res);

    }
}

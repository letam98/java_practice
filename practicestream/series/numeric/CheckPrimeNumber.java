package practicestream.series.numeric;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CheckPrimeNumber {
    public static void main(String[] args) {
        List<Integer> primeNumber = Arrays.asList(12,34,45,67,78,22);
        List<Integer> res =primNumberAre(primeNumber);
        System.out.println(res);

    }

    private static List<Integer> primNumberAre(List<Integer> primeNumber) {
        List<Integer> nums=new ArrayList<>();
        for (int num:primeNumber) {
            if(num <= 1)
            {
                return null;
            }

            boolean isPrime=true;

        for (int i=2;i<num/2;i++) {
            if (num % i == 0) {
                isPrime = false;
                break;
            }
        }
            if (isPrime)
            {
               nums.add(num);
            }

        }
        return nums;
    }
}

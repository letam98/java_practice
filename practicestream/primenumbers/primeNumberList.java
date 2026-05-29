package practicestream.primenumbers;

import java.util.Arrays;
import java.util.List;

public class primeNumberList {
    public static void main(String[] args) {

        List<Integer> data= Arrays.asList(1,2,3,4,6,7,8,9,10,11,23);

        for(int n:data)
        {
           boolean isPrime=true;
           if(n <=1)
           {
               isPrime=false;
           }
           for(int i=2;i<=n/2;i++)
           {
              if(n % i == 0)
              {
                  isPrime=false;
                  break;
              }
           }

           if(isPrime)
           {
               System.out.println("prime number is : "+n+ " and status is :"+isPrime);
           }else {
               System.out.println("not prime number is : "+n+ " and status is :"+isPrime);
           }
        }
    }
}

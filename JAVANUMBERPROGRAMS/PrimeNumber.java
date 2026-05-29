package JAVANUMBERPROGRAMS;

import java.util.Map;

public class PrimeNumber {
    public static void main(String[] args) {
        int num=12871;
        boolean isPrime=true;
        if(num <=1)
        {
            isPrime=false;
        }

        for(int i=2;i< Math.sqrt(num);i++)
        {
            if(num % i == 0)
            {
                 isPrime=false;
                 break;
            }
        }
            System.out.println(isPrime ? "prime" :"not prime");
    }
}

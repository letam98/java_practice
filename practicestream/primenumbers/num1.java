package practicestream.primenumbers;

public class num1 {
    public static void main(String[] args) {
        int num=2;

        boolean isPrime=true;
        if(num <= 1)
        {
            isPrime=false;
        }

        for(int i=2;i<=Math.sqrt(num);i++)
        {
            if(num % i == 0)
            {
                isPrime=false;
                break;
            }
        }

        System.out.println(isPrime ? "prime" : "not prime");
    }
}

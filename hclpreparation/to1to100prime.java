package hclpreparation;

public class to1to100prime {
    public static void main(String[] args) {
        int num=100;

        for (int i=1;i<=num;i++)
        {
            boolean isPrime=true;
            if (i <= 1)
            {
                isPrime=false;
            }
            for(int j=2;j<=i/2;j++)
            {
                if(i%j == 0)
                {
                    isPrime=false;
                    break;
                }
            }

            if (isPrime)
            {
                System.out.print(" "+i);
            }
        }
    }
}

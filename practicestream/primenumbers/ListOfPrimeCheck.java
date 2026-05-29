package practicestream.primenumbers;

public class ListOfPrimeCheck {
    public static void main(String[] args) {
        int[] arr={2,3,4,11,12,34};

        for (int numbers:arr) {
            boolean isPrime=true;
            if(numbers <= 1)
            {
                isPrime=false;
            }else{
                for(int i=2;i<=numbers/2;i++)
                {
                    if(numbers % i == 0)
                    {
                        isPrime=false;
                        break;
                    }
                }

                    System.out.println(isPrime ? "prime" + " and value is "+numbers:"not palindrome " + "value is "+numbers);

            }

        }
    }
}

package JAVANUMBERPROGRAMS;

public class PalindromeList {
    public static void main(String[] args) {
        int a[]={2,45,32,12,89,87};

        for(int data:a)
        {
            boolean isPrime=true;
            if(data <=1)
            {
                isPrime=false;
            }else{
                for (int i=2;i<Math.sqrt(data);i++)
                {
                    if(data % i == 0)
                    {
                        isPrime=false;
                        break;
                    }
                }
                if(isPrime)
                {
                    System.out.println("prime number sare :" +data);
                }
            }
        }
    }
}

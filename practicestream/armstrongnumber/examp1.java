package practicestream.armstrongnumber;

public class examp1 {
    public static void main(String[] args) {
        int num=153;
        int sum=0;
        int org=num;

        while (num > 0)
        {
            int rem =num % 10;
            sum =sum + rem * rem * rem;
            num /= 10;

        }

        if(org == sum)
        {
            System.out.println("Armstrong numbre");
        }else{
            System.out.println("not armstrong number");
        }
    }
}

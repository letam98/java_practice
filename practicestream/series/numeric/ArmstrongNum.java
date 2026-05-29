package practicestream.series.numeric;

public class ArmstrongNum {
    public static void main(String[] args) {
        int num=153;

        int org=num;
        int sum=0;

        while (num > 0)
        {
            int rem = num % 10; //rem  153/10 =150 =3
            sum = sum + rem * rem * rem;
            num =num /10; // divide number 153/10 =15*10=150
        }

        if(sum == org)
        {
            System.out.println("armstrong");
        }else {
            System.out.println("not armstrong");
        }
    }
}

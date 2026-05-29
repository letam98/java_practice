package practicestream.series.numeric;

public class ArmStrongNumberList {
    public static void main(String[] args) {
        int[] arr={153,232,111};


        for (int num:arr)
        {
            int org=num;
            int sum=0;

            while (num > 0)
          {
              int rem = num % 10;
              sum = sum + rem * rem * rem;
              num = num / 10;

          }
            if(sum == org)
            {
                System.out.println(org + ": Armstrong");
            }else {
                System.out.println("not armstrong");
            }
        }
    }
}

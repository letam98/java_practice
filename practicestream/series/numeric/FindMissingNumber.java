package practicestream.series.numeric;

public class FindMissingNumber {
    public static void main(String[] args) {
        int[] arr={4,1,3,6};
        int num=6;

       for(int i=1;i<=num;i++)
       {
           boolean isFound=false;
           for(int n1:arr)
           {
               if(n1 == i)
               {
                  isFound=true;
                  break;
               }
           }

           if (!isFound)
           {
               System.out.println("missing number is :"+i);
           }

       }
    }
}

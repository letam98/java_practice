package dsaproblem.problems;

import java.util.Arrays;

//simple multipe inital with 10 and sum plus this
public class ArraySum {
    public static void main(String[] args) {
        int[] a={2,3,4};
        int k=45;
       int res = sumOfBoth(a);
       int sum =res+k;
        System.out.println(sum);

        System.out.println("stream api");

     int num1 =   Arrays.stream(a)
                .reduce(0,(num,val) -> num * 10 + val);
     sum=num1+k;
        System.out.println(sum);



    }

    private static int sumOfBoth(int[] a) {
        int num=0; //2  20+3 =23 230+4=234
        for(int numbers:a)
        {
           num =num * 10 + numbers; // 0 * 10 + 9 =9
        }
        return num;
    }


}

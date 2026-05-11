package dsaproblem.problems;
//simple multipe inital with 10 and sum plus this
public class ArraySum {
    public static void main(String[] args) {
        int[] a={9,3,7,9};
        int k=45;
       int res = sumOfBoth(a);
       int sum =res+k;
        System.out.println(sum);
    }

    private static int sumOfBoth(int[] a) {
        int num=0;
        for(int numbers:a)
        {
           num =num * 10 + numbers;
        }
        return num;
    }
}

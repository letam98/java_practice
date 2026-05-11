package recursion;

public class SumOfDigit {
    public static void main(String[] args) {
        int num=1876660;
      int sum =  sumOfDigit(num);
        System.out.println(sum);
    }

    private static int sumOfDigit(int num) {
        if (num == 0)
              return 0;
        return  num % 10 + sumOfDigit(num / 10);
    }
}

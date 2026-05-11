package recursion;

public class Factorial {
    public static void main(String[] args) {
        int n=5;

        int fact =factorialNumber(n);
        System.out.println(fact);
    }

    private static int factorialNumber(int n) {
        if(n == 1)
            return 1;
        return n * factorialNumber(n - 1);
    }
}

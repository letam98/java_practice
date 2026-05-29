package practicestream.series.numeric;

public class Fibonaci {
    public static void main(String[] args) {
        int num=5;
        int res =fibonacci(num);
        System.out.println(res);
    }

    private static int fibonacci(int num) {

        if(num == 0 )
        {
            return 1;
        }
        if(num ==1)
        {
            return 1;
        }
        return fibonacci(num - 1) +fibonacci(num - 2);
    }
}

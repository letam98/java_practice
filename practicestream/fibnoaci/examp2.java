package practicestream.fibnoaci;

public class examp2 {
    public static void main(String[] args) {
        int num=10;

       int res = fibo(num);
        System.out.println(res);
    }

    private static int fibo(int num) {
        if(num <= 1)
        {
            return num;
        }
        return fibo(num-1) + fibo(num-2);
    }
}

package JAVANUMBERPROGRAMS;

public class Fibnoci {
    public static void main(String[] args) {
        int fib=10;
        int n1=0;
        int n2=1;
        int res=0;

        for (int i=2;i<=fib;i++)
        {
            res=n1+n2;
            System.out.println(res);
            n1=n2;
            n2=res;
        }
        System.out.println(res);
    }
}

package practicestream.fibnoaci;

public class exam1 {

    public static void main(String[] args) {
        int num=10;
        int num1=0;
        int num2=1;

        for(int i=2;i<=num;i++)
        {
            int res= num1+num2;
            System.out.println(res);
            num1=num2;
            num2=res;

        }
    }
}

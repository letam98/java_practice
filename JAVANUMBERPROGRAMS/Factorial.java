package JAVANUMBERPROGRAMS;

public class Factorial {
    public static void main(String[] args) {
        int numbers=10;
        int fact=1;

        for(int i=1;i<=numbers;i++)
        {
            fact = fact*i;
        }

        System.out.println(fact);
    }
}

package exceptionhandling;

import java.util.Scanner;

public class test1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.print("Enter the number :");
        int num=sc.nextInt();

        try {
            int res = 6 / num;


            System.out.println(res);
        }catch (Exception e)
        {
            System.out.println(e);
        }

    }
}

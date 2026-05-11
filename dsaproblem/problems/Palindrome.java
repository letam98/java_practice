package dsaproblem.problems;

public class Palindrome {

    public static void main(String[] args) {
        int number=1231;
        boolean value =palindrom(number);
        if(value)
        {
            System.out.println("palindrome");
        }else {
            System.out.println("not palindrome");
        }
    }

    private static boolean palindrom(int number) {
        if(number < 0)
        {
            return false;
        }
        int original=number;
        int rev=0;
         while (original > 0)
         {
             int rem= original % 10;
             rev= rev * 10 + rem;
             original =original/10;
         }
         if(rev == number)
         {
             return true;
         }else{
             return false;
         }
    }
}

/*
*
*
*
*
* */

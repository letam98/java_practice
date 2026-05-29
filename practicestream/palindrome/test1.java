package practicestream.palindrome;

public class test1 {
    public static void main(String[] args) {
        int n=7121;

        int org=n;
        int rev=0;

        while (n > 0)
        {
            int rem= n % 10;
            rev =rev * 10 +rem;
            n= n/10;
        }

        System.out.println(org == rev ? "palindrome" :"not palindrom");
    }
}

package practicestream.series;

public class ConvertStringTOInteger {
    public static void main(String[] args) {
        String s="1234";
        int res =0;


        for(int i=0;i<=s.length()-1;i++)
        {
            char ch=s.charAt(i);
            int digit = ch - '0';
            res =res *10+digit;
        }
        System.out.println(res);
    }
}

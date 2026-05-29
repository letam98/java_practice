package practicestream.series;

public class CompressString {
    public static void main(String[] args) {
        String compress="aabbcccczzzza";

        String res="";
        int count=1;

        for(int i=0;i<compress.length();i++)
        {
            if(i < compress.length()-1 && compress.charAt(i) == compress.charAt(i+1))
            {
                count++;
            }else{
                res =res + compress.charAt(i) +""+count;
                count=1;
            }
        }
        System.out.println(res);
    }
}

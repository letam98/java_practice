package practicestream.series;

public class FindFirstNonRepeatedCharacter {
    public static void main(String[] args) {
        String details="ketan ashok kanoje";

        for(int i= 0;i<details.length();i++)
        {
            char ch =details.charAt(i);
            if(ch == ' ')
            {
                continue;
            }
            if(details.indexOf(ch) == details.lastIndexOf(ch))
            {
                System.out.println("first non repeated character :" +ch);
                break;
            }
        }
    }
}

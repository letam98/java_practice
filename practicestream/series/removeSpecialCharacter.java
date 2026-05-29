package practicestream.series;

public class removeSpecialCharacter {
    public static void main(String[] args) {
        String name="ket&%an^182";

        String res ="";

      String newOut =  name.replaceAll("[^a-zA-Z]","");
        System.out.println(newOut);

        System.out.println("second way");

        for (char ch:name.toCharArray()
             ) {
            if(Character.isLetter(ch))
            {
                res =res +ch;
            }
        }
        System.out.println(res);
    }
}

package StreamString;

public class RemoveDuplicate {
    public static void main(String[] args) {
        String removeDup="ketankk";
      String dup =  removeDup.chars()
                .distinct()
                .mapToObj(ch -> String.valueOf((char) ch))
                .reduce("",(a, b) -> a+b);
        System.out.println(dup);

    }
}

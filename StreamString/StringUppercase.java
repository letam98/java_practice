package StreamString;

public class StringUppercase {
    public static void main(String[] args) {
        String upper="ketan kanoje";

      String upperCase =  upper.chars()
                .mapToObj(ch -> String.valueOf((char) ch).toUpperCase())
                .reduce("",(a,b) -> a+b);

        System.out.println(upperCase);


    }
}

package programs;

import java.util.Arrays;

public class ReverseString {
    public static void main(String[] args) {
        String data="ketan ashok kanoje";
        String reverse= Arrays.stream(data.split(""))
                .reduce("",(a,b) -> b+a);

        System.out.println(reverse);
    }
}

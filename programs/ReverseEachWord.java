package programs;

import java.util.Arrays;
import java.util.stream.Collectors;

public class ReverseEachWord {
    public static void main(String[] args) {
        String input ="ketan ashok kanoje";
        reverseEachword(input);
    }

    private static void reverseEachword(String input) {
        String result = Arrays.stream(input.split(" "))
                .map(word ->new StringBuffer(word)
                 .reverse().toString())
                .collect(Collectors.joining(" "));

        System.out.println(result);

    }
}

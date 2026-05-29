package JAVANUMBERPROGRAMS;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ReverseNumber {
    public static void main(String[] args) {
        int number=121;
        int rev=0;

        int original=number;

        while (number > 0)
        {
            int rem =number % 10;
            rev =rev * 10 +rem;
            number = number /10;
        }

        if(original == rev)
        {
            System.out.println("palindrome ");

        }else {
            System.out.println("not palindrom");
        }

     List<Integer> number1 =   Stream.of(number)
                .sorted(Comparator.reverseOrder())
                .collect(Collectors.toList());

        System.out.println(number1);

        int numberw = 72882828;

        List<Integer> number3 = new StringBuilder(String.valueOf(numberw))
                .reverse()
                .chars()
                .map(c -> c - '0')
                .boxed()
                .collect(Collectors.toList());

        System.out.println(number3);

    }
}

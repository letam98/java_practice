package practicestream.primenumbers;

import java.util.stream.IntStream;

public class streamexample {
    public static void main(String[] args) {
        int num=7;


        IntStream.rangeClosed(2, 50)
                .filter(n -> n > 1 &&
                        IntStream.range(2, n)
                                .noneMatch(i -> n % i == 0))
                .forEach(System.out::println);

    }
}

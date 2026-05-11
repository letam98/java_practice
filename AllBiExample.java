import java.util.function.BiFunction;
import java.util.function.BiPredicate;

public class AllBiExample {
    public static void main(String[] args) {

        BiPredicate<Integer,Integer> biPre = (a,b) -> a.equals(b);
        BiPredicate<Integer,Integer> res =Integer::equals;

        System.out.println(biPre.test(11,11));

        System.out.println(res.test(12,13));

        BiFunction<Integer,Integer,Integer> biFunction= (a,b) -> a*b;
        System.out.println(biFunction.apply(12,12));
    }
}

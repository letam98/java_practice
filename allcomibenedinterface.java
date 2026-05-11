import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class allcomibenedinterface {
    public static void main(String[] args) {
        Predicate<Integer> number= x->x %2 ==0;
//        System.out.println(  number.test(13));

        Function<Integer,Integer> function= x ->x * 2;
//        System.out.println( function.apply(10));

        Consumer<Integer> consumer= x->System.out.println(x);
//        consumer.accept(40);

        Supplier<Integer> supplier= () -> 100;
//        supplier.get();

        if(number.test(supplier.get()))
        {
            consumer.accept(function.apply(supplier.get()));
        }
    }
}

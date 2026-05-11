import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class Stream1 {
    public static void main(String[] args) {
        List<Integer> data= Arrays.asList(12,44,56,12);
       Stream<Integer>  data1= data.stream();
        System.out.println(data1);

        String[] names={"ketan","manoj","suraj"};
        Stream<String> stream =Arrays.stream(names);
    }
}

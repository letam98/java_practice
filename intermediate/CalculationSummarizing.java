package intermediate;

import java.util.Arrays;
import java.util.IntSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class CalculationSummarizing {
    public static void main(String[] args) {
        List<Integer> details= Arrays.asList(12,4,23,45,1,98);
     IntSummaryStatistics intSummaryStatistics= details.stream()
                .collect(Collectors.summarizingInt(x->x));

        System.out.println("max element is :" +intSummaryStatistics.getMax());
        System.out.println("min element is :" +intSummaryStatistics.getMin());
        System.out.println("average element is :" +intSummaryStatistics.getAverage());
        System.out.println("count element is :" +intSummaryStatistics.getCount());


        Long count = details.stream().collect(Collectors.counting());
        System.out.println(count);

        List<String> companys =Arrays.asList("persistent","mahindra","eka","infosys");
      Map<Integer,List<String>> list =companys.stream().collect(Collectors.groupingBy(String::length));

        System.out.println(list);


        Map.Entry<Integer,String> list2 =companys.stream()
                        .collect(Collectors.groupingBy(String::length,
                                Collectors.joining(", ")))
                .entrySet()
                .stream()
                .max(Map.Entry.comparingByKey())
                .get();

        Map.Entry<Integer, String> result = companys.stream()
                .collect(Collectors.groupingBy(String::length, Collectors.joining(", ")))
                .entrySet()
                .stream()
                .max(Map.Entry.comparingByKey())
                .get();


        System.out.println(list2);


    }
}

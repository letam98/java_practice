package practicestream.Anagram;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class examp1 {
    public static void main(String[] args) {
        String[] str={"eat", "tea", "tan", "ate", "nat", "bat"};
     Map<String, List<String>> data = Arrays.stream(str)
                .collect(Collectors.groupingBy(s->{
                    char[] ch =s.toCharArray();
                    Arrays.sort(ch);
                    return new String(ch);
                }));

        System.out.println(data);
    }
}
